package org.main.btrc_simulating_website_project.service;

import org.main.btrc_simulating_website_project.model.ApplicationStatus;
import org.main.btrc_simulating_website_project.model.ComplianceRecord;
import org.main.btrc_simulating_website_project.model.DecisionRecord;
import org.main.btrc_simulating_website_project.model.DecisionType;
import org.main.btrc_simulating_website_project.model.LicenseApplication;
import org.main.btrc_simulating_website_project.model.LicenseHistoryEntry;
import org.main.btrc_simulating_website_project.model.LicenseRegistryRecord;
import org.main.btrc_simulating_website_project.model.LicensingOfficer;
import org.main.btrc_simulating_website_project.model.NotificationRecord;
import org.main.btrc_simulating_website_project.model.RepeatOffenderFlag;
import org.main.btrc_simulating_website_project.model.RequestType;
import org.main.btrc_simulating_website_project.model.ViolationReport;
import org.main.btrc_simulating_website_project.model.WarningRecord;

import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Business logic of User-7 Goals 3 to 8:
 * Goal-3 Suspension and Reinstatement, Goal-4 Revocation, Goal-5 Registry Inquiry,
 * Goal-6 Expiry Monitoring, Goal-7 Information Request Follow-up, Goal-8 Licensing Activity Report.
 */
public class LicenseOversightService {

    public static final int REMINDER_GAP_DAYS = 7;
    public static final int MIN_REASON_LENGTH = 10;
    public static final List<String> EXPIRY_FILTERS =
            List.of("Next 30 days", "Next 60 days", "Next 90 days", "Already expired");
    public static final List<String> PERIODS = List.of("All time", "Last 30 days", "Last 90 days");

    private final LicensingOfficer officer;
    private final RecordKeeper recordKeeper = new RecordKeeper();

    public LicenseOversightService(LicensingOfficer officer) {
        this.officer = officer;
    }

    // ------------------------------------------------------------ shared queries

    public ArrayList<LicenseRegistryRecord> searchLicenses(String keyword, String status) {
        String key = keyword == null ? "" : keyword.trim().toLowerCase();
        ArrayList<LicenseRegistryRecord> result = new ArrayList<>();
        for (LicenseRegistryRecord l : Stores.LICENSES.readAll()) {
            if (status != null && !status.equals("All") && !l.getStatus().equals(status)) {
                continue;
            }
            String text = (l.getLicenseNumber() + " " + Stores.operatorName(l.getOperatorId()) + " "
                    + l.getCategory()).toLowerCase();
            if (key.isEmpty() || text.contains(key)) {
                result.add(l);
            }
        }
        result.sort(Comparator.comparing(LicenseRegistryRecord::getLicenseNumber));
        return result;
    }

    /** {warnings (U3-3), repeat-offender flags (U3-7), open violations (U9-5)} of an operator. */
    public int[] complianceCounts(String operatorId) {
        int warnings = 0;
        int flags = 0;
        int open = 0;
        for (ComplianceRecord r : Stores.COMPLIANCE.readAll()) {
            if (!r.getOperatorId().equals(operatorId)) {
                continue;
            }
            if (r instanceof WarningRecord) {
                warnings++;
            } else if (r instanceof RepeatOffenderFlag) {
                flags++;
            } else if (r instanceof ViolationReport v && !v.isResolved()) {
                open++;
            }
        }
        return new int[]{warnings, flags, open};
    }

    public String describeLicense(LicenseRegistryRecord l) {
        int[] c = complianceCounts(l.getOperatorId());
        StringBuilder sb = new StringBuilder();
        sb.append("License ").append(l.getLicenseNumber()).append("  -  ").append(l.getStatus()).append('\n');
        sb.append("Holder: ").append(Stores.operatorName(l.getOperatorId())).append('\n');
        sb.append("Category: ").append(l.getCategory()).append('\n');
        sb.append("Issued: ").append(l.getIssueDate()).append("   Expires: ").append(l.getExpiryDate()).append('\n');
        sb.append("Address: ").append(l.getBusinessAddress()).append("   Phone: ").append(l.getContactPhone()).append('\n');
        sb.append("Compliance: ").append(c[0]).append(" warning(s) (U3-3), ")
                .append(c[1] > 0 ? "repeat-offender FLAGGED (U3-7), " : "no repeat-offender flag (U3-7), ")
                .append(c[2]).append(" open violation(s) (U9-5)\n");
        sb.append("History:\n");
        if (l.getHistory().isEmpty()) {
            sb.append("  (none)\n");
        }
        for (LicenseHistoryEntry h : l.getHistory()) {
            sb.append("  ").append(h.getChangeDate()).append("  ").append(h.getChangeType()).append(": ")
                    .append(h.getFieldName()).append("  ").append(h.getOldValue()).append(" -> ")
                    .append(h.getNewValue()).append('\n');
        }
        return sb.toString();
    }

    /** Applies a change to one license, writes license history, status history, notification and audit entry. */
    private OperationResult changeLicenseStatus(String licenseNumber, String newStatus, String changeType,
                                                String reason, java.util.function.Function<LicenseRegistryRecord, String> check) {
        try {
            ArrayList<LicenseRegistryRecord> all = Stores.LICENSES.readAll();
            LicenseRegistryRecord license = null;
            for (LicenseRegistryRecord l : all) {
                if (l.getLicenseNumber().equals(licenseNumber)) {
                    license = l;
                }
            }
            if (license == null) {
                return OperationResult.fail("License " + licenseNumber + " was not found.");
            }
            String problem = check.apply(license);
            if (problem != null) {
                return OperationResult.fail(problem);
            }
            String old = license.getStatus();
            license.setStatus(newStatus);
            license.addHistory(new LicenseHistoryEntry(LocalDate.now(), "-", changeType, "Status", old, newStatus));
            Stores.LICENSES.writeAll(all);
            recordKeeper.writeStatusHistory(licenseNumber, old, newStatus, officer, changeType + ": " + reason);
            recordKeeper.sendNotification(license.getOperatorId(), licenseNumber,
                    "Your license " + licenseNumber + " status changed from " + old + " to " + newStatus
                            + ". Reason: " + reason);
            recordKeeper.writeAudit(officer, changeType.toUpperCase().replace(' ', '_'), licenseNumber,
                    old + " -> " + newStatus + ". " + reason);
            return OperationResult.ok("License " + licenseNumber + " is now " + newStatus + ". The operator was notified.");
        } catch (StorageException e) {
            return OperationResult.fail("Data file error. Nothing was saved: " + e.getMessage());
        }
    }

    private String reasonProblem(String reason) {
        if (reason == null || reason.trim().length() < MIN_REASON_LENGTH) {
            return "A reason of at least " + MIN_REASON_LENGTH + " characters is required.";
        }
        return null;
    }

    // ------------------------------------------------------- Goal-3 suspension

    public OperationResult suspend(String licenseNumber, String reason, LocalDate reviewDate) {
        String problem = reasonProblem(reason);
        if (problem != null) {
            return OperationResult.fail(problem);
        }
        if (reviewDate == null || !reviewDate.isAfter(LocalDate.now())) {
            return OperationResult.fail("Enter a future date on which the suspension will be reviewed.");
        }
        return changeLicenseStatus(licenseNumber, LicenseRegistryRecord.SUSPENDED, "Suspension",
                reason.trim() + " (review on " + reviewDate + ")", l -> {
                    if (!l.isActive()) {
                        return "Only an Active license can be suspended. This license is " + l.getStatus() + ".";
                    }
                    int[] c = complianceCounts(l.getOperatorId());
                    if (c[0] + c[1] + c[2] == 0) {
                        return "There are no compliance grounds (U3-3 warnings, U3-7 flag, U9-5 violations) "
                                + "for suspending this license.";
                    }
                    return null;
                });
    }

    public OperationResult reinstate(String licenseNumber, String reason) {
        String problem = reasonProblem(reason);
        if (problem != null) {
            return OperationResult.fail(problem);
        }
        return changeLicenseStatus(licenseNumber, LicenseRegistryRecord.ACTIVE, "Reinstatement", reason.trim(), l -> {
            if (!LicenseRegistryRecord.SUSPENDED.equals(l.getStatus())) {
                return "Only a Suspended license can be reinstated. This license is " + l.getStatus() + ".";
            }
            if (complianceCounts(l.getOperatorId())[2] > 0) {
                return "The operator still has open violations (U9-5). Resolve them before reinstating.";
            }
            if (l.getExpiryDate().isBefore(LocalDate.now())) {
                return "The license expired on " + l.getExpiryDate() + " and cannot be reinstated.";
            }
            return null;
        });
    }

    // -------------------------------------------------------- Goal-4 revocation

    /** Null when the license can be revoked, otherwise the reason it cannot. */
    public String revocationProblem(LicenseRegistryRecord l) {
        if (LicenseRegistryRecord.REVOKED.equals(l.getStatus())) {
            return "The license is already revoked.";
        }
        boolean suspended = LicenseRegistryRecord.SUSPENDED.equals(l.getStatus());
        boolean repeat = complianceCounts(l.getOperatorId())[1] > 0;
        if (!suspended && !repeat) {
            return "A license can be revoked only when it is Suspended or the operator is flagged as a "
                    + "repeat offender (U3-7).";
        }
        return null;
    }

    public OperationResult revoke(String licenseNumber, String reason) {
        String problem = reasonProblem(reason);
        if (problem != null) {
            return OperationResult.fail(problem);
        }
        OperationResult result = changeLicenseStatus(licenseNumber, LicenseRegistryRecord.REVOKED, "Revocation",
                reason.trim(), this::revocationProblem);
        if (!result.isSuccess()) {
            return result;
        }
        // open change requests for a revoked license cannot continue
        int rejected = 0;
        ArrayList<LicenseApplication> apps = Stores.APPLICATIONS.readAll();
        for (LicenseApplication app : apps) {
            if (licenseNumber.equals(app.getLinkedLicenseNumber()) && !app.getStatus().isFinal()) {
                String old = app.getStatus().getLabel();
                app.setStatus(ApplicationStatus.REJECTED);
                app.setLockedBy(null);
                app.touch();
                recordKeeper.writeStatusHistory(app.getRequestId(), old, "Rejected", officer,
                        "License " + licenseNumber + " was revoked");
                recordKeeper.sendNotification(app.getOperatorId(), app.getRequestId(),
                        "Request " + app.getRequestId() + " was rejected because license " + licenseNumber
                                + " was revoked.");
                rejected++;
            }
        }
        if (rejected > 0) {
            Stores.APPLICATIONS.writeAll(apps);
        }
        return OperationResult.ok(result.getMessage() + " " + rejected + " open change request(s) were rejected.");
    }

    // ------------------------------------------------------ Goal-6 expiry monitoring

    public ArrayList<LicenseRegistryRecord> expiringLicenses(String filter) {
        LocalDate today = LocalDate.now();
        ArrayList<LicenseRegistryRecord> result = new ArrayList<>();
        for (LicenseRegistryRecord l : Stores.LICENSES.readAll()) {
            boolean expiredDate = l.getExpiryDate().isBefore(today);
            boolean live = l.isActive() || LicenseRegistryRecord.EXPIRED.equals(l.getStatus());
            if (!live) {
                continue;
            }
            boolean match;
            if ("Already expired".equals(filter)) {
                match = expiredDate;
            } else {
                int days = filter == null ? 90 : Integer.parseInt(filter.replaceAll("\\D", ""));
                match = !expiredDate && !l.getExpiryDate().isAfter(today.plusDays(days));
            }
            if (match) {
                result.add(l);
            }
        }
        result.sort(Comparator.comparing(LicenseRegistryRecord::getExpiryDate));
        return result;
    }

    public OperationResult sendRenewalReminder(String licenseNumber) {
        try {
            LicenseRegistryRecord license = null;
            for (LicenseRegistryRecord l : Stores.LICENSES.readAll()) {
                if (l.getLicenseNumber().equals(licenseNumber)) {
                    license = l;
                }
            }
            if (license == null) {
                return OperationResult.fail("License " + licenseNumber + " was not found.");
            }
            for (LicenseApplication app : Stores.APPLICATIONS.readAll()) {
                if (app.getRequestType() == RequestType.RENEWAL && licenseNumber.equals(app.getLinkedLicenseNumber())
                        && !app.getStatus().isFinal()) {
                    return OperationResult.fail("A renewal request (" + app.getRequestId()
                            + ") is already in progress for this license.");
                }
            }
            LocalDateTime limit = LocalDateTime.now().minusDays(REMINDER_GAP_DAYS);
            for (NotificationRecord n : Stores.NOTIFICATIONS.readAll()) {
                if (licenseNumber.equals(n.getReferenceId()) && n.getMessage().startsWith("Renewal reminder")
                        && n.getSentAt().isAfter(limit)) {
                    return OperationResult.fail("A reminder was already sent on " + n.getSentAt().toLocalDate()
                            + ". Reminders are sent at most once every " + REMINDER_GAP_DAYS + " days.");
                }
            }
            recordKeeper.sendNotification(license.getOperatorId(), licenseNumber,
                    "Renewal reminder: license " + licenseNumber + " expires on " + license.getExpiryDate() + ".");
            recordKeeper.writeAudit(officer, "RENEWAL_REMINDER", licenseNumber, "Reminder sent");
            return OperationResult.ok("Renewal reminder sent to " + Stores.operatorName(license.getOperatorId()) + ".");
        } catch (StorageException e) {
            return OperationResult.fail("Data file error: " + e.getMessage());
        }
    }

    public OperationResult markExpired(String licenseNumber) {
        return changeLicenseStatus(licenseNumber, LicenseRegistryRecord.EXPIRED, "Expiry", "Expiry date passed", l -> {
            if (!l.isActive()) {
                return "The license is already " + l.getStatus() + ".";
            }
            if (!l.getExpiryDate().isBefore(LocalDate.now())) {
                return "The license has not reached its expiry date (" + l.getExpiryDate() + ").";
            }
            return null;
        });
    }

    // -------------------------------------------------- Goal-7 information follow-up

    public ArrayList<LicenseApplication> pendingInformationRequests() {
        ArrayList<LicenseApplication> result = new ArrayList<>();
        for (LicenseApplication app : Stores.APPLICATIONS.readAll()) {
            boolean mine = app.getAssignedOfficerId() == null
                    || app.getAssignedOfficerId().equals(officer.getUserId());
            if (app.getStatus() == ApplicationStatus.INFO_REQUESTED && mine) {
                result.add(app);
            }
        }
        result.sort(Comparator.comparing(LicenseApplication::getInfoDeadline,
                Comparator.nullsLast(Comparator.naturalOrder())));
        return result;
    }

    private OperationResult changeRequest(String requestId, String action,
                                          java.util.function.Function<LicenseApplication, String> apply) {
        try {
            ArrayList<LicenseApplication> all = Stores.APPLICATIONS.readAll();
            LicenseApplication app = null;
            for (LicenseApplication a : all) {
                if (a.getRequestId().equals(requestId)) {
                    app = a;
                }
            }
            if (app == null || app.getStatus() != ApplicationStatus.INFO_REQUESTED) {
                return OperationResult.fail("Request " + requestId + " is no longer waiting for information.");
            }
            String message = apply.apply(app);
            if (message.startsWith("!")) {
                return OperationResult.fail(message.substring(1));
            }
            Stores.APPLICATIONS.writeAll(all);
            recordKeeper.writeAudit(officer, action, requestId, message);
            return OperationResult.ok(message);
        } catch (StorageException e) {
            return OperationResult.fail("Data file error: " + e.getMessage());
        }
    }

    public OperationResult recordInformationReceived(String requestId, String note) {
        String problem = reasonProblem(note);
        if (problem != null) {
            return OperationResult.fail(problem);
        }
        return changeRequest(requestId, "INFO_RECEIVED", app -> {
            app.setStatus(ApplicationStatus.INFO_PROVIDED);
            app.setLockedBy(null);
            app.touch();
            recordKeeper.writeStatusHistory(requestId, "Info Requested", "Info Provided", officer, note.trim());
            return "Information recorded. " + requestId + " is back in the review queue as Info Provided.";
        });
    }

    public OperationResult sendInformationReminder(String requestId) {
        return changeRequest(requestId, "INFO_REMINDER", app -> {
            if (app.getInfoDeadline() != null && app.getInfoDeadline().isBefore(LocalDate.now())) {
                return "!The deadline has already passed. Reject the request instead.";
            }
            LocalDateTime limit = LocalDateTime.now().minusDays(REMINDER_GAP_DAYS);
            for (NotificationRecord n : Stores.NOTIFICATIONS.readAll()) {
                if (requestId.equals(n.getReferenceId()) && n.getMessage().startsWith("Information reminder")
                        && n.getSentAt().isAfter(limit)) {
                    return "!A reminder was already sent on " + n.getSentAt().toLocalDate() + ".";
                }
            }
            recordKeeper.sendNotification(app.getOperatorId(), requestId, "Information reminder: please provide "
                    + app.getRequestedItems() + " before " + app.getInfoDeadline() + ".");
            return "Reminder sent to " + Stores.operatorName(app.getOperatorId()) + ".";
        });
    }

    public OperationResult rejectOverdue(String requestId, String note) {
        String problem = reasonProblem(note);
        if (problem != null) {
            return OperationResult.fail(problem);
        }
        return changeRequest(requestId, "REJECT_OVERDUE", app -> {
            if (app.getInfoDeadline() == null || !app.getInfoDeadline().isBefore(LocalDate.now())) {
                return "!The response deadline (" + app.getInfoDeadline() + ") has not passed yet.";
            }
            app.setStatus(ApplicationStatus.REJECTED);
            app.setLockedBy(null);
            app.touch();
            recordKeeper.writeStatusHistory(requestId, "Info Requested", "Rejected", officer,
                    "Deadline missed. " + note.trim());
            recordKeeper.sendNotification(app.getOperatorId(), requestId,
                    "Request " + requestId + " was rejected because the requested information was not provided.");
            return "Request " + requestId + " rejected because the deadline was missed.";
        });
    }

    // ----------------------------------------------------------- Goal-8 report

    public List<String[]> activityReport(String period) {
        LocalDate from = "Last 30 days".equals(period) ? LocalDate.now().minusDays(30)
                : "Last 90 days".equals(period) ? LocalDate.now().minusDays(90) : LocalDate.MIN;
        List<String[]> rows = new ArrayList<>();
        ArrayList<LicenseApplication> apps = Stores.APPLICATIONS.readAll();
        apps.removeIf(a -> a.getDateSubmitted().isBefore(from));
        for (RequestType type : RequestType.values()) {
            int total = 0, progress = 0, rejected = 0, done = 0;
            for (LicenseApplication a : apps) {
                if (a.getRequestType() != type) {
                    continue;
                }
                total++;
                if (a.getStatus() == ApplicationStatus.REJECTED) {
                    rejected++;
                } else if (a.getStatus().isFinal()) {
                    done++;
                } else {
                    progress++;
                }
            }
            rows.add(new String[]{"Requests", type.getLabel() + " - total", String.valueOf(total)});
            rows.add(new String[]{"Requests", type.getLabel() + " - in progress", String.valueOf(progress)});
            rows.add(new String[]{"Requests", type.getLabel() + " - rejected", String.valueOf(rejected)});
            rows.add(new String[]{"Requests", type.getLabel() + " - issued / completed", String.valueOf(done)});
        }
        long pendingDays = 0;
        int pendingCount = 0;
        for (LicenseApplication a : apps) {
            if (!a.getStatus().isFinal()) {
                pendingDays += ChronoUnit.DAYS.between(a.getDateSubmitted(), LocalDate.now());
                pendingCount++;
            }
        }
        rows.add(new String[]{"Requests", "Average days pending (open requests)",
                pendingCount == 0 ? "0" : String.valueOf(pendingDays / pendingCount)});
        for (String status : List.of(LicenseRegistryRecord.ACTIVE, LicenseRegistryRecord.EXPIRED,
                LicenseRegistryRecord.SUSPENDED, LicenseRegistryRecord.REVOKED)) {
            int n = 0;
            for (LicenseRegistryRecord l : Stores.LICENSES.readAll()) {
                if (l.getStatus().equals(status)) {
                    n++;
                }
            }
            rows.add(new String[]{"License registry", status + " licenses", String.valueOf(n)});
        }
        for (DecisionType type : DecisionType.values()) {
            int n = 0;
            for (DecisionRecord d : Stores.DECISIONS.readAll()) {
                if (d.getDecisionType() == type && !d.getDecidedAt().toLocalDate().isBefore(from)) {
                    n++;
                }
            }
            rows.add(new String[]{"Officer decisions", type.getLabel(), String.valueOf(n)});
        }
        return rows;
    }

    public OperationResult exportReport(String period, List<String[]> rows) {
        try {
            Path file = ReportWriter.write("licensing_activity_report", "BTRC Licensing Activity Report (" + period + ")",
                    List.of("Section", "Item", "Count"), rows);
            recordKeeper.writeAudit(officer, "EXPORT_REPORT", "LICENSING_REPORT", file.toString());
            return OperationResult.ok("Report saved to " + file.toAbsolutePath());
        } catch (StorageException e) {
            return OperationResult.fail(e.getMessage());
        }
    }

    public void logInquiry(String keyword, String status) {
        try {
            recordKeeper.writeAudit(officer, "LICENSE_INQUIRY", "REGISTRY",
                    "keyword='" + (keyword == null ? "" : keyword) + "', status=" + status);
        } catch (StorageException ignored) {
            // an inquiry is read-only; a failed audit write must not block the search
        }
    }
}
