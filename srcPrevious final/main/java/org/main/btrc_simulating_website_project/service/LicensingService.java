package org.main.btrc_simulating_website_project.service;

import org.main.btrc_simulating_website_project.model.ApplicationStatus;
import org.main.btrc_simulating_website_project.model.ApprovalRecord;
import org.main.btrc_simulating_website_project.model.ApprovalStatus;
import org.main.btrc_simulating_website_project.model.BackgroundRecord;
import org.main.btrc_simulating_website_project.model.ComplianceRecord;
import org.main.btrc_simulating_website_project.model.ComplianceStanding;
import org.main.btrc_simulating_website_project.model.DecisionInput;
import org.main.btrc_simulating_website_project.model.DecisionRecord;
import org.main.btrc_simulating_website_project.model.DecisionType;
import org.main.btrc_simulating_website_project.model.FeeRecord;
import org.main.btrc_simulating_website_project.model.LicenseApplication;
import org.main.btrc_simulating_website_project.model.LicenseDocument;
import org.main.btrc_simulating_website_project.model.LicenseHistoryEntry;
import org.main.btrc_simulating_website_project.model.LicenseRegistryRecord;
import org.main.btrc_simulating_website_project.model.LicensingOfficer;
import org.main.btrc_simulating_website_project.model.Operator;
import org.main.btrc_simulating_website_project.model.RepeatOffenderFlag;
import org.main.btrc_simulating_website_project.model.RequestType;
import org.main.btrc_simulating_website_project.model.ViolationReport;
import org.main.btrc_simulating_website_project.model.WarningRecord;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Business logic of User-7 (Licensing Officer):
 * Goal-1 Review License Application and Issue License,
 * Goal-2 License Renewal Processing (Renewal / Transfer / Amendment).
 */
public class LicensingService {

    public static final int GRACE_PERIOD_DAYS = 90;
    public static final int LICENSE_VALIDITY_YEARS = 5;
    public static final int MIN_NOTES_LENGTH = 10;

    public static final List<String> LICENSE_CATEGORIES = List.of(
            "ISP (Internet Service Provider)",
            "Mobile Network Operator",
            "Nationwide Telecom Services",
            "Interconnection Exchange",
            "International Gateway",
            "Tower Sharing Provider");

    public static final List<String> REASON_CODES = List.of(
            "RC-01 Incomplete documents",
            "RC-02 Background check failed",
            "RC-03 Fee not paid",
            "RC-04 Compliance violations",
            "RC-05 Ineligible license category",
            "RC-06 Other");

    private final LicensingOfficer officer;
    private final RecordKeeper recordKeeper = new RecordKeeper();

    public LicensingService(LicensingOfficer officer) {
        this.officer = officer;
    }

    public LicensingOfficer getOfficer() { return officer; }

    // ------------------------------------------------------------------ queries

    /** Licensing queue filtered by request type, status and a free-text keyword (all optional). */
    public ArrayList<LicenseApplication> search(RequestType type, ApplicationStatus status, String keyword) {
        String key = keyword == null ? "" : keyword.trim().toLowerCase();
        ArrayList<LicenseApplication> result = new ArrayList<>();
        for (LicenseApplication app : Stores.APPLICATIONS.readAll()) {
            if (type != null && app.getRequestType() != type) {
                continue;
            }
            if (status != null && app.getStatus() != status) {
                continue;
            }
            if (!key.isEmpty()) {
                String text = (app.getRequestId() + " " + Stores.operatorName(app.getOperatorId()) + " "
                        + app.getProposedCategory() + " " + app.getStatus()).toLowerCase();
                if (!text.contains(key)) {
                    continue;
                }
            }
            result.add(app);
        }
        result.sort(Comparator.comparing(LicenseApplication::getDateSubmitted));
        return result;
    }

    public LicenseApplication findRequest(String requestId) {
        for (LicenseApplication app : Stores.APPLICATIONS.readAll()) {
            if (app.getRequestId().equals(requestId)) {
                return app;
            }
        }
        return null;
    }

    public ArrayList<LicenseDocument> getDocuments(String requestId) {
        ArrayList<LicenseDocument> result = new ArrayList<>();
        for (LicenseDocument doc : Stores.DOCUMENTS.readAll()) {
            if (doc.getRequestId().equals(requestId)) {
                result.add(doc);
            }
        }
        return result;
    }

    public BackgroundRecord getBackground(String subjectId) {
        for (BackgroundRecord record : Stores.BACKGROUNDS.readAll()) {
            if (record.getSubjectId().equals(subjectId)) {
                return record;
            }
        }
        return null;
    }

    public FeeRecord getFee(String requestId) {
        for (FeeRecord fee : Stores.FEES.readAll()) {
            if (fee.getRequestId().equals(requestId)) {
                return fee;
            }
        }
        return null;
    }

    public ApprovalRecord getApproval(String requestId) {
        for (ApprovalRecord approval : Stores.APPROVALS.readAll()) {
            if (approval.getRequestId().equals(requestId)) {
                return approval;
            }
        }
        return null;
    }

    public LicenseRegistryRecord findLicense(String licenseNumber) {
        if (licenseNumber == null) {
            return null;
        }
        for (LicenseRegistryRecord license : Stores.LICENSES.readAll()) {
            if (license.getLicenseNumber().equals(licenseNumber)) {
                return license;
            }
        }
        return null;
    }

    public ArrayList<ComplianceRecord> getComplianceRecords(String operatorId) {
        ArrayList<ComplianceRecord> result = new ArrayList<>();
        for (ComplianceRecord record : Stores.COMPLIANCE.readAll()) {
            if (record.getOperatorId().equals(operatorId)) {
                result.add(record);
            }
        }
        return result;
    }

    /** Compliance Standing from U3-3, U3-7, U9-5 and the fee information of U12-1. */
    public ComplianceStanding getComplianceStanding(LicenseApplication app) {
        int warnings = 0;
        boolean repeat = false;
        int openViolations = 0;
        for (ComplianceRecord record : getComplianceRecords(app.getOperatorId())) {
            if (record instanceof WarningRecord) {
                warnings++;
            } else if (record instanceof RepeatOffenderFlag) {
                repeat = true;
            } else if (record instanceof ViolationReport violation && !violation.isResolved()) {
                openViolations++;
            }
        }
        FeeRecord fee = getFee(app.getRequestId());
        return new ComplianceStanding(warnings, repeat, openViolations, fee != null && fee.isPaid());
    }

    public ArrayList<org.main.btrc_simulating_website_project.model.StatusHistoryEntry> getHistory(String requestId) {
        return recordKeeper.getStatusHistory(requestId);
    }

    /** Subject whose background record (U4-10) must be complete: the transferee for a transfer. */
    public String getBackgroundSubject(LicenseApplication app) {
        if (app.getRequestType() == RequestType.TRANSFER && app.getTransfereeId() != null) {
            return app.getTransfereeId();
        }
        return app.getOperatorId();
    }

    /** True when the license can still be changed: Active, or Expired but inside the grace period. */
    public boolean isWithinChangeWindow(LicenseRegistryRecord license) {
        if (license == null) {
            return false;
        }
        if (license.isActive()) {
            return true;
        }
        if (LicenseRegistryRecord.SUSPENDED.equals(license.getStatus())
                || LicenseRegistryRecord.REVOKED.equals(license.getStatus())) {
            return false;
        }
        return !LocalDate.now().isAfter(license.getExpiryDate().plusDays(GRACE_PERIOD_DAYS));
    }

    // ------------------------------------------------------------ start review

    /** Start Review for both goals: checks status, assignment/lock and (for changes) the license record. */
    public OperationResult startReview(String requestId) {
        try {
            ArrayList<LicenseApplication> all = Stores.APPLICATIONS.readAll();
            LicenseApplication app = pick(all, requestId);
            if (app == null) {
                return OperationResult.fail("Request " + requestId + " was not found.");
            }
            if (app.getStatus() != ApplicationStatus.SUBMITTED && app.getStatus() != ApplicationStatus.INFO_PROVIDED) {
                return OperationResult.fail("Review cannot start. The status must be Submitted or Info Provided "
                        + "but it is " + app.getStatus() + ".");
            }
            if (app.isHeldByAnotherOfficer(officer.getUserId())) {
                return OperationResult.fail("This request is assigned to / locked by another officer ("
                        + (app.getAssignedOfficerId() != null ? app.getAssignedOfficerId() : app.getLockedBy()) + ").");
            }
            if (app.getRequestType() != RequestType.NEW_APPLICATION) {
                LicenseRegistryRecord license = findLicense(app.getLinkedLicenseNumber());
                if (license == null) {
                    return OperationResult.fail("The linked license record " + app.getLinkedLicenseNumber()
                            + " does not exist in the license registry (U4-4).");
                }
                if (!isWithinChangeWindow(license)) {
                    return OperationResult.fail("License " + license.getLicenseNumber() + " expired on "
                            + license.getExpiryDate() + " and is outside the " + GRACE_PERIOD_DAYS + "-day grace period.");
                }
                for (LicenseApplication other : all) {
                    boolean sameLicense = app.getLinkedLicenseNumber().equals(other.getLinkedLicenseNumber());
                    boolean open = other.getStatus() == ApplicationStatus.UNDER_REVIEW
                            || other.getStatus() == ApplicationStatus.INFO_REQUESTED
                            || other.getStatus() == ApplicationStatus.PENDING_APPROVAL
                            || other.getStatus() == ApplicationStatus.APPROVED;
                    if (sameLicense && open && !other.getRequestId().equals(app.getRequestId())) {
                        return OperationResult.fail("Another change request (" + other.getRequestId()
                                + ") is already open for license " + app.getLinkedLicenseNumber() + ".");
                    }
                }
            }
            ApplicationStatus old = app.getStatus();
            app.setAssignedOfficerId(officer.getUserId());
            app.setLockedBy(officer.getUserId());
            app.setStatus(ApplicationStatus.UNDER_REVIEW);
            app.touch();
            Stores.APPLICATIONS.writeAll(all);
            recordKeeper.writeStatusHistory(requestId, old.getLabel(), app.getStatus().getLabel(), officer,
                    "Review started and assigned to " + officer.getFullName());
            recordKeeper.writeAudit(officer, "START_REVIEW", requestId, "Review started");
            return OperationResult.ok("Review started. The request is now assigned to you and Under Review.");
        } catch (StorageException e) {
            return OperationResult.fail("Data file error: " + e.getMessage());
        }
    }

    // ----------------------------------------------------- requirement checks

    /**
     * Lists what is still missing before a request can be forwarded for approval
     * (verified mandatory documents, background, fee, category, validity of the change window).
     */
    public List<String> findMissingRequirements(LicenseApplication app, String selectedCategory) {
        List<String> missing = new ArrayList<>();
        List<LicenseDocument> documents = getDocuments(app.getRequestId());
        if (documents.isEmpty()) {
            missing.add("No documents are on file (U4-3).");
        }
        for (LicenseDocument doc : documents) {
            if (doc.isMandatory() && !doc.isVerified()) {
                missing.add("Mandatory document not verified (U4-3): " + doc.getDocumentName()
                        + " [" + doc.getVerificationStatus() + "]");
            }
        }
        RequestType type = app.getRequestType();
        if (type == RequestType.NEW_APPLICATION || type == RequestType.TRANSFER) {
            String subject = getBackgroundSubject(app);
            BackgroundRecord background = getBackground(subject);
            String who = type == RequestType.TRANSFER ? "transferee " : "applicant ";
            if (background == null || !background.isComplete()) {
                missing.add("Background record of the " + who + Stores.operatorName(subject)
                        + " (U4-10) is missing or incomplete.");
            }
        }
        FeeRecord fee = getFee(app.getRequestId());
        if (fee == null || !fee.isPaid()) {
            missing.add("Fee has not been paid (U12-1).");
        }
        if (type == RequestType.NEW_APPLICATION) {
            if (selectedCategory == null || selectedCategory.isBlank()) {
                missing.add("A license category has not been selected.");
            }
        } else {
            LicenseRegistryRecord license = findLicense(app.getLinkedLicenseNumber());
            if (!isWithinChangeWindow(license)) {
                missing.add("The license is not Active or inside the grace period (U4-4).");
            }
            if (type == RequestType.RENEWAL && license != null && app.getProposedExpiry() != null
                    && !app.getProposedExpiry().isAfter(license.getExpiryDate())) {
                missing.add("The proposed expiry date must be after the current expiry date.");
            }
            if (type == RequestType.TRANSFER && (app.getTransfereeId() == null
                    || app.getTransfereeId().equals(app.getOperatorId()))) {
                missing.add("A valid transferee different from the transferor is required.");
            }
        }
        return missing;
    }

    /** Validation of the decision entered by the officer (field level checks). */
    public List<String> validateDecision(LicenseApplication app, DecisionInput input) {
        List<String> errors = new ArrayList<>();
        if (input.getDecisionType() == null) {
            errors.add("Select a decision.");
            return errors;
        }
        if (input.getReviewNotes() == null || input.getReviewNotes().trim().length() < MIN_NOTES_LENGTH) {
            errors.add("Review notes are required (at least " + MIN_NOTES_LENGTH + " characters).");
        }
        switch (input.getDecisionType()) {
            case REJECT -> {
                if (input.getReasonCode() == null || input.getReasonCode().isBlank()) {
                    errors.add("A reason code is required to reject.");
                }
            }
            case REQUEST_INFO -> {
                if (input.getRequestedItems() == null || input.getRequestedItems().isBlank()) {
                    errors.add("Enter at least one requested item.");
                }
                if (input.getDeadline() == null || !input.getDeadline().isAfter(LocalDate.now())) {
                    errors.add("The deadline must be a future date.");
                }
            }
            case FORWARD -> {
                List<String> missing = findMissingRequirements(app, input.getCategory());
                if (!missing.isEmpty()) {
                    errors.add("Cannot forward for approval. Missing: " + String.join("; ", missing));
                }
            }
        }
        return errors;
    }

    // --------------------------------------------------------- submit decision

    /**
     * Submit Decision (Event-8/9): checks the request was not modified by someone else, saves the
     * decision record, updates the status, routes/notifies and writes history and audit log.
     */
    public OperationResult submitDecision(String requestId, int loadedVersion, DecisionInput input) {
        try {
            ArrayList<LicenseApplication> all = Stores.APPLICATIONS.readAll();
            LicenseApplication app = pick(all, requestId);
            if (app == null) {
                return OperationResult.fail("Request " + requestId + " was not found.");
            }
            if (app.getVersion() != loadedVersion
                    || !officer.getUserId().equals(app.getAssignedOfficerId())
                    || app.getStatus() != ApplicationStatus.UNDER_REVIEW) {
                return OperationResult.fail("The request was modified by another user or is no longer assigned "
                        + "to you. Please reload it.");
            }
            List<String> errors = validateDecision(app, input);
            if (!errors.isEmpty()) {
                return OperationResult.fail(String.join("\n", errors));
            }

            ApplicationStatus old = app.getStatus();
            String decisionId = String.format("DEC-%04d", Stores.DECISIONS.readAll().size() + 1);
            Stores.DECISIONS.add(new DecisionRecord(decisionId, requestId, officer.getUserId(), input));

            String message;
            switch (input.getDecisionType()) {
                case FORWARD -> {
                    if (app.getRequestType() == RequestType.NEW_APPLICATION) {
                        app.setProposedCategory(input.getCategory());
                    }
                    app.setStatus(ApplicationStatus.PENDING_APPROVAL);
                    ArrayList<ApprovalRecord> approvals = Stores.APPROVALS.readAll();
                    approvals.removeIf(a -> a.getRequestId().equals(requestId));
                    approvals.add(new ApprovalRecord(requestId, ApprovalStatus.PENDING, null, null));
                    Stores.APPROVALS.writeAll(approvals);
                    recordKeeper.sendNotification("QUEUE:Licensing Approval", requestId,
                            "Request " + requestId + " has been forwarded for approval (" + decisionId + ").");
                    message = "Forwarded to the Licensing Approval queue (U11-1). Decision " + decisionId + " saved.";
                }
                case REQUEST_INFO -> {
                    app.setStatus(ApplicationStatus.INFO_REQUESTED);
                    app.setRequestedItems(input.getRequestedItems());
                    app.setInfoDeadline(input.getDeadline());
                    app.setResponseTimerStart(LocalDateTime.now());
                    recordKeeper.sendNotification(app.getOperatorId(), requestId,
                            "Additional information requested: " + input.getRequestedItems()
                                    + ". Deadline: " + input.getDeadline() + ".");
                    message = "Additional information requested from the operator. Response timer started. Decision "
                            + decisionId + " saved.";
                }
                default -> {
                    app.setStatus(ApplicationStatus.REJECTED);
                    recordKeeper.sendNotification(app.getOperatorId(), requestId,
                            "Request " + requestId + " was rejected. Reason: " + input.getReasonCode() + ".");
                    message = "Request rejected (" + input.getReasonCode() + "). Decision " + decisionId + " saved.";
                }
            }
            app.setLockedBy(null);
            app.touch();
            Stores.APPLICATIONS.writeAll(all);
            recordKeeper.writeStatusHistory(requestId, old.getLabel(), app.getStatus().getLabel(), officer,
                    input.getDecisionType().getLabel());
            recordKeeper.writeAudit(officer, "SUBMIT_DECISION", requestId,
                    input.getDecisionType().getLabel() + " (" + decisionId + ")");
            return OperationResult.ok(message);
        } catch (StorageException e) {
            return OperationResult.fail("Data file error. The decision was not saved: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------- issue license

    /** Goal-1 Event-10: Issue License for an application approved through U11-1. */
    public OperationResult issueLicense(String requestId, int loadedVersion) {
        try {
            ArrayList<LicenseApplication> all = Stores.APPLICATIONS.readAll();
            LicenseApplication app = pick(all, requestId);
            if (app == null || app.getRequestType() != RequestType.NEW_APPLICATION) {
                return OperationResult.fail("Only an approved New Application can be issued a license.");
            }
            if (app.getVersion() != loadedVersion || app.isHeldByAnotherOfficer(officer.getUserId())) {
                return OperationResult.fail("The application was modified by another user. Please reload it.");
            }
            ApprovalRecord approval = getApproval(requestId);
            if (app.getStatus() != ApplicationStatus.APPROVED || approval == null || !approval.isApproved()) {
                return OperationResult.fail("The approval (U11-1) is not available. Status is " + app.getStatus() + ".");
            }
            FeeRecord fee = getFee(requestId);
            if (fee == null || !fee.isPaid()) {
                return OperationResult.fail("The fee (U12-1) has not been paid.");
            }
            ArrayList<LicenseRegistryRecord> licenses = Stores.LICENSES.readAll();
            for (LicenseRegistryRecord license : licenses) {
                if (license.isActive() && license.getOperatorId().equals(app.getOperatorId())
                        && license.getCategory().equals(app.getProposedCategory())) {
                    return OperationResult.fail("A conflicting active license (" + license.getLicenseNumber()
                            + ") already exists for this operator and category.");
                }
            }
            String licenseNumber = nextLicenseNumber(licenses);
            Operator operator = Stores.findOperator(app.getOperatorId());
            LicenseRegistryRecord created = new LicenseRegistryRecord(licenseNumber, app.getOperatorId(),
                    app.getProposedCategory(), LocalDate.now(), LocalDate.now().plusYears(LICENSE_VALIDITY_YEARS),
                    LicenseRegistryRecord.ACTIVE,
                    operator == null ? "" : operator.getAddress(), operator == null ? "" : operator.getPhone());
            created.addHistory(new LicenseHistoryEntry(LocalDate.now(), requestId, "Issued", "License",
                    "-", licenseNumber));
            licenses.add(created);
            Stores.LICENSES.writeAll(licenses);

            ApplicationStatus old = app.getStatus();
            app.setStatus(ApplicationStatus.ISSUED);
            app.setIssuedLicenseNumber(licenseNumber);
            app.setLockedBy(null);
            app.touch();
            Stores.APPLICATIONS.writeAll(all);

            recordKeeper.writeStatusHistory(requestId, old.getLabel(), app.getStatus().getLabel(), officer,
                    "License " + licenseNumber + " issued");
            recordKeeper.sendNotification(app.getOperatorId(), requestId,
                    "Your license " + licenseNumber + " has been issued. Valid until "
                            + created.getExpiryDate() + ".");
            recordKeeper.writeAudit(officer, "ISSUE_LICENSE", requestId, "License " + licenseNumber + " issued");
            return OperationResult.ok("License " + licenseNumber + " issued and registered (U4-4). "
                    + "The operator has been notified.");
        } catch (StorageException e) {
            return OperationResult.fail("Data file error. The license was not issued: " + e.getMessage());
        }
    }

    // ------------------------------------------------------ apply approved change

    /** Goal-2: apply an approved Renewal / Transfer / Amendment and keep the old data in the license history. */
    public OperationResult applyApprovedChange(String requestId, int loadedVersion) {
        try {
            ArrayList<LicenseApplication> all = Stores.APPLICATIONS.readAll();
            LicenseApplication app = pick(all, requestId);
            if (app == null || app.getRequestType() == RequestType.NEW_APPLICATION) {
                return OperationResult.fail("Only an approved Renewal, Transfer or Amendment can be applied.");
            }
            if (app.getVersion() != loadedVersion || app.isHeldByAnotherOfficer(officer.getUserId())) {
                return OperationResult.fail("The request was modified by another user. Please reload it.");
            }
            ApprovalRecord approval = getApproval(requestId);
            if (app.getStatus() != ApplicationStatus.APPROVED || approval == null || !approval.isApproved()) {
                return OperationResult.fail("The approval (U11-1) is not available. Status is " + app.getStatus() + ".");
            }
            FeeRecord fee = getFee(requestId);
            if (fee == null || !fee.isPaid()) {
                return OperationResult.fail("The fee (U12-1) has not been paid.");
            }
            ArrayList<LicenseRegistryRecord> licenses = Stores.LICENSES.readAll();
            LicenseRegistryRecord license = null;
            for (LicenseRegistryRecord candidate : licenses) {
                if (candidate.getLicenseNumber().equals(app.getLinkedLicenseNumber())) {
                    license = candidate;
                }
            }
            if (license == null) {
                return OperationResult.fail("The linked license record was not found in the registry (U4-4).");
            }
            String summary;
            switch (app.getRequestType()) {
                case RENEWAL -> {
                    LocalDate oldExpiry = license.getExpiryDate();
                    license.setExpiryDate(app.getProposedExpiry());
                    license.setStatus(LicenseRegistryRecord.ACTIVE);
                    license.addHistory(new LicenseHistoryEntry(LocalDate.now(), requestId, "Renewal",
                            "Expiry date", oldExpiry.toString(), app.getProposedExpiry().toString()));
                    summary = "Expiry date moved from " + oldExpiry + " to " + app.getProposedExpiry();
                }
                case TRANSFER -> {
                    String oldHolder = Stores.operatorName(license.getOperatorId());
                    license.setOperatorId(app.getTransfereeId());
                    license.addHistory(new LicenseHistoryEntry(LocalDate.now(), requestId, "Transfer",
                            "License holder", oldHolder, Stores.operatorName(app.getTransfereeId())));
                    summary = "License holder changed from " + oldHolder + " to "
                            + Stores.operatorName(app.getTransfereeId());
                }
                default -> {
                    String field = app.getAmendmentField();
                    String oldValue;
                    if ("Business Address".equals(field)) {
                        oldValue = license.getBusinessAddress();
                        license.setBusinessAddress(app.getProposedValue());
                    } else if ("Contact Phone".equals(field)) {
                        oldValue = license.getContactPhone();
                        license.setContactPhone(app.getProposedValue());
                    } else {
                        oldValue = license.getCategory();
                        license.setCategory(app.getProposedValue());
                    }
                    license.addHistory(new LicenseHistoryEntry(LocalDate.now(), requestId, "Amendment",
                            field, oldValue, app.getProposedValue()));
                    summary = field + " changed from '" + oldValue + "' to '" + app.getProposedValue() + "'";
                }
            }
            Stores.LICENSES.writeAll(licenses);

            ApplicationStatus old = app.getStatus();
            app.setStatus(ApplicationStatus.COMPLETED);
            app.setLockedBy(null);
            app.touch();
            Stores.APPLICATIONS.writeAll(all);

            recordKeeper.writeStatusHistory(requestId, old.getLabel(), app.getStatus().getLabel(), officer, summary);
            recordKeeper.sendNotification(app.getOperatorId(), requestId,
                    "Your " + app.getRequestType() + " request " + requestId + " has been completed. " + summary + ".");
            recordKeeper.writeAudit(officer, "APPLY_" + app.getRequestType().name(), requestId, summary);
            return OperationResult.ok("Approved change applied to license " + license.getLicenseNumber()
                    + ". " + summary + ". The previous information is kept in the license history.");
        } catch (StorageException e) {
            return OperationResult.fail("Data file error. The change was not applied: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------ helpers

    private LicenseApplication pick(List<LicenseApplication> all, String requestId) {
        for (LicenseApplication app : all) {
            if (app.getRequestId().equals(requestId)) {
                return app;
            }
        }
        return null;
    }

    private String nextLicenseNumber(List<LicenseRegistryRecord> licenses) {
        int max = 0;
        for (LicenseRegistryRecord license : licenses) {
            String number = license.getLicenseNumber();
            int dash = number.lastIndexOf('-');
            try {
                max = Math.max(max, Integer.parseInt(number.substring(dash + 1)));
            } catch (NumberFormatException ignored) {
                // number not in the expected format: ignore it for sequencing
            }
        }
        return String.format("LIC-%d-%04d", LocalDate.now().getYear(), max + 1);
    }
}
