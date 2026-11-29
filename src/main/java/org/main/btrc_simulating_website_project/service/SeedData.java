package org.main.btrc_simulating_website_project.service;

import org.main.btrc_simulating_website_project.model.ApplicationStatus;
import org.main.btrc_simulating_website_project.model.ApprovalRecord;
import org.main.btrc_simulating_website_project.model.ApprovalStatus;
import org.main.btrc_simulating_website_project.model.BackgroundRecord;
import org.main.btrc_simulating_website_project.model.BtrcUser;
import org.main.btrc_simulating_website_project.model.ComplaintCase;
import org.main.btrc_simulating_website_project.model.ComplaintReviewRecord;
import org.main.btrc_simulating_website_project.model.ComplaintStatus;
import org.main.btrc_simulating_website_project.model.ComplianceRecord;
import org.main.btrc_simulating_website_project.model.DivisionHead;
import org.main.btrc_simulating_website_project.model.FeeRecord;
import org.main.btrc_simulating_website_project.model.LicenseApplication;
import org.main.btrc_simulating_website_project.model.LicenseDocument;
import org.main.btrc_simulating_website_project.model.LicenseRegistryRecord;
import org.main.btrc_simulating_website_project.model.LicensingOfficer;
import org.main.btrc_simulating_website_project.model.Operator;
import org.main.btrc_simulating_website_project.model.Project;
import org.main.btrc_simulating_website_project.model.ProjectStatus;
import org.main.btrc_simulating_website_project.model.RepeatOffenderFlag;
import org.main.btrc_simulating_website_project.model.RequestType;
import org.main.btrc_simulating_website_project.model.StatusHistoryEntry;
import org.main.btrc_simulating_website_project.model.ViolationReport;
import org.main.btrc_simulating_website_project.model.WarningRecord;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Creates the data files with sample data the first time the application runs.
 * The records owned by other users (U3, U4, U9, U10, U11, U12) are not built in this module,
 * so sample copies are stored here to let the User-7 and User-8 workflows run end to end.
 * A file that already exists is never overwritten.
 */
public final class SeedData {
    public static final String OFFICER_ID = "EMP-LO-001";
    public static final String HEAD_ID = "EMP-DH-001";
    private static final String DIVISION = "Licensing and Compliance Division";

    private SeedData() { }

    public static void ensureSampleData() {
        if (!Stores.USERS.exists()) seedUsers();
        if (!Stores.OPERATORS.exists()) seedOperators();
        if (!Stores.LICENSES.exists()) seedLicenses();
        if (!Stores.APPLICATIONS.exists()) seedApplications();
        if (!Stores.COMPLIANCE.exists()) seedCompliance();
        if (!Stores.COMPLAINTS.exists()) seedComplaints();
        if (!Stores.PROJECTS.exists()) seedProjects();
        // data files that start empty
        if (!Stores.DECISIONS.exists()) Stores.DECISIONS.writeAll(new ArrayList<>());
        if (!Stores.AUDIT.exists()) Stores.AUDIT.writeAll(new ArrayList<>());
        if (!Stores.NOTIFICATIONS.exists()) Stores.NOTIFICATIONS.writeAll(new ArrayList<>());
        if (!Stores.COMPLAINT_REVIEWS.exists()) Stores.COMPLAINT_REVIEWS.writeAll(new ArrayList<>());
        if (!Stores.PROJECT_REVIEWS.exists()) Stores.PROJECT_REVIEWS.writeAll(new ArrayList<>());
    }

    private static LocalDate daysAgo(int days) { return LocalDate.now().minusDays(days); }

    private static void seedUsers() {
        ArrayList<BtrcUser> users = new ArrayList<>();
        users.add(new LicensingOfficer(OFFICER_ID, "Rahim Chowdhury", "rahim.chowdhury@btrc.gov.bd",
                "01711000001", "Licensing Division"));
        users.add(new DivisionHead(HEAD_ID, "Dr. Nasrin Sultana", "nasrin.sultana@btrc.gov.bd",
                "01711000002", DIVISION));
        Stores.USERS.writeAll(users);
    }

    private static void seedOperators() {
        ArrayList<Operator> ops = new ArrayList<>();
        ops.add(new Operator("OP-001", "Padma Telecom Ltd.", "info@padmatelecom.example", "01800000001", "12 Motijheel C/A, Dhaka"));
        ops.add(new Operator("OP-002", "Meghna Broadband Ltd.", "info@meghna.example", "01800000002", "45 Agrabad, Chattogram"));
        ops.add(new Operator("OP-003", "Jamuna Connect Ltd.", "info@jamunaconnect.example", "01800000003", "8 Zindabazar, Sylhet"));
        ops.add(new Operator("OP-004", "Surma Net Services", "info@surmanet.example", "01800000004", "21 Uposhohor, Sylhet"));
        ops.add(new Operator("OP-005", "Karnaphuli Digital Ltd.", "info@karnaphuli.example", "01800000005", "3 GEC Circle, Chattogram"));
        ops.add(new Operator("OP-006", "Teesta Wireless Ltd.", "info@teesta.example", "01800000006", "17 Station Road, Rangpur"));
        Stores.OPERATORS.writeAll(ops);

        ArrayList<BackgroundRecord> bg = new ArrayList<>();
        bg.add(new BackgroundRecord("OP-001", true, "No adverse findings."));
        bg.add(new BackgroundRecord("OP-002", true, "Clear. Two earlier warnings on file."));
        bg.add(new BackgroundRecord("OP-003", false, "Director identity documents still being checked."));
        bg.add(new BackgroundRecord("OP-004", true, "No adverse findings."));
        bg.add(new BackgroundRecord("OP-005", true, "No adverse findings."));
        bg.add(new BackgroundRecord("OP-006", true, "No adverse findings."));
        Stores.BACKGROUNDS.writeAll(bg);
    }

    private static void seedLicenses() {
        ArrayList<LicenseRegistryRecord> list = new ArrayList<>();
        LocalDate now = LocalDate.now();
        list.add(new LicenseRegistryRecord("LIC-2021-0001", "OP-001", "ISP (Internet Service Provider)",
                now.minusYears(5).plusDays(20), now.plusDays(20), LicenseRegistryRecord.ACTIVE,
                "12 Motijheel C/A, Dhaka", "01800000001"));
        list.add(new LicenseRegistryRecord("LIC-2020-0002", "OP-002", "Mobile Network Operator",
                now.minusYears(5).minusDays(30), now.minusDays(30), LicenseRegistryRecord.EXPIRED,
                "45 Agrabad, Chattogram", "01800000002"));
        list.add(new LicenseRegistryRecord("LIC-2022-0003", "OP-003", "Nationwide Telecom Services",
                now.minusYears(3), now.plusYears(2), LicenseRegistryRecord.ACTIVE,
                "8 Zindabazar, Sylhet", "01800000003"));
        list.add(new LicenseRegistryRecord("LIC-2023-0004", "OP-005", "Tower Sharing Provider",
                now.minusYears(2), now.plusYears(3), LicenseRegistryRecord.ACTIVE,
                "3 GEC Circle, Chattogram", "01800000005"));
        list.add(new LicenseRegistryRecord("LIC-2021-0005", "OP-006", "ISP (Internet Service Provider)",
                now.minusYears(4), now.plusMonths(2), LicenseRegistryRecord.ACTIVE,
                "17 Station Road, Rangpur", "01800000006"));
        list.add(new LicenseRegistryRecord("LIC-2022-0006", "OP-004", "ISP (Internet Service Provider)",
                now.minusYears(5).plusDays(45), now.plusDays(45), LicenseRegistryRecord.ACTIVE,
                "21 Uposhohor, Sylhet", "01800000004"));
        list.add(new LicenseRegistryRecord("LIC-2019-0007", "OP-003", "Interconnection Exchange",
                now.minusYears(5).minusDays(10), now.minusDays(10), LicenseRegistryRecord.ACTIVE,
                "8 Zindabazar, Sylhet", "01800000003"));
        list.add(new LicenseRegistryRecord("LIC-2021-0008", "OP-005", "International Gateway",
                now.minusYears(3), now.plusYears(2), LicenseRegistryRecord.SUSPENDED,
                "3 GEC Circle, Chattogram", "01800000005"));
        list.add(new LicenseRegistryRecord("LIC-2022-0010", "OP-002", "ISP (Internet Service Provider)",
                now.minusYears(2), now.plusYears(3), LicenseRegistryRecord.ACTIVE,
                "45 Agrabad, Chattogram", "01800000002"));
        Stores.LICENSES.writeAll(list);
    }

    private static LicenseApplication newApp(String id, String op, String category, int ageDays,
                                             ApplicationStatus status) {
        return new LicenseApplication(id, op, RequestType.NEW_APPLICATION, category, daysAgo(ageDays), status);
    }

    private static LicenseApplication changeApp(String id, String op, RequestType type, String license,
                                                int ageDays, ApplicationStatus status) {
        LicenseApplication app = new LicenseApplication(id, op, type, null, daysAgo(ageDays), status);
        app.setLinkedLicenseNumber(license);
        return app;
    }

    private static void addDocs(ArrayList<LicenseDocument> docs, String req, boolean allVerified, String... names) {
        int n = 1;
        for (String name : names) {
            boolean mandatory = !name.startsWith("(opt) ");
            String label = mandatory ? name : name.substring(6);
            String status = (allVerified || !mandatory || n > 1) ? LicenseDocument.VERIFIED : LicenseDocument.PENDING;
            docs.add(new LicenseDocument(req + "-D" + n, req, label, mandatory, status));
            n++;
        }
    }

    private static void seedApplications() {
        ArrayList<LicenseApplication> apps = new ArrayList<>();
        ArrayList<LicenseDocument> docs = new ArrayList<>();
        ArrayList<FeeRecord> fees = new ArrayList<>();
        ArrayList<ApprovalRecord> approvals = new ArrayList<>();
        String[] newDocs = {"Trade License Copy", "Technical Proposal", "Financial Statement", "(opt) Company Profile"};
        String[] changeDocs = {"Request Form", "Compliance Certificate", "Tax Clearance"};

        // ---- New applications (Goal-1)
        apps.add(newApp("APP-2026-001", "OP-001", "ISP (Internet Service Provider)", 12, ApplicationStatus.SUBMITTED));
        addDocs(docs, "APP-2026-001", true, newDocs);
        fees.add(new FeeRecord("APP-2026-001", 150000, true, "RCP-90001"));

        apps.add(newApp("APP-2026-002", "OP-002", "Mobile Network Operator", 20, ApplicationStatus.SUBMITTED));
        addDocs(docs, "APP-2026-002", false, newDocs);       // first mandatory document still Pending
        fees.add(new FeeRecord("APP-2026-002", 500000, false, ""));

        apps.add(newApp("APP-2026-003", "OP-003", "Tower Sharing Provider", 8, ApplicationStatus.SUBMITTED));
        addDocs(docs, "APP-2026-003", true, newDocs);        // OP-003 background incomplete
        fees.add(new FeeRecord("APP-2026-003", 120000, true, "RCP-90003"));

        apps.add(newApp("APP-2026-004", "OP-004", "ISP (Internet Service Provider)", 30, ApplicationStatus.INFO_PROVIDED));
        addDocs(docs, "APP-2026-004", true, newDocs);
        fees.add(new FeeRecord("APP-2026-004", 150000, true, "RCP-90004"));

        LicenseApplication heldElsewhere = newApp("APP-2026-005", "OP-005", "Nationwide Telecom Services", 25,
                ApplicationStatus.SUBMITTED);
        heldElsewhere.setAssignedOfficerId("EMP-LO-002");
        heldElsewhere.setLockedBy("EMP-LO-002");
        apps.add(heldElsewhere);
        addDocs(docs, "APP-2026-005", true, newDocs);
        fees.add(new FeeRecord("APP-2026-005", 300000, true, "RCP-90005"));

        LicenseApplication approved = newApp("APP-2026-006", "OP-006", "Interconnection Exchange", 40,
                ApplicationStatus.APPROVED);
        approved.setAssignedOfficerId(OFFICER_ID);
        apps.add(approved);
        addDocs(docs, "APP-2026-006", true, newDocs);
        fees.add(new FeeRecord("APP-2026-006", 250000, true, "RCP-90006"));
        approvals.add(new ApprovalRecord("APP-2026-006", ApprovalStatus.APPROVED, "Licensing Committee", daysAgo(3)));

        LicenseApplication info1 = newApp("APP-2026-007", "OP-004", "Tower Sharing Provider", 18,
                ApplicationStatus.INFO_REQUESTED);
        info1.setAssignedOfficerId(OFFICER_ID);
        info1.setRequestedItems("Updated tower site list\nInsurance certificate");
        info1.setInfoDeadline(LocalDate.now().plusDays(5));
        info1.setResponseTimerStart(daysAgo(9).atTime(10, 0));
        apps.add(info1);
        addDocs(docs, "APP-2026-007", true, newDocs);
        fees.add(new FeeRecord("APP-2026-007", 120000, true, "RCP-90007"));

        LicenseApplication info2 = newApp("APP-2026-008", "OP-001", "International Gateway", 33,
                ApplicationStatus.INFO_REQUESTED);
        info2.setAssignedOfficerId(OFFICER_ID);
        info2.setRequestedItems("Audited financial statement 2025");
        info2.setInfoDeadline(LocalDate.now().minusDays(3));
        info2.setResponseTimerStart(daysAgo(17).atTime(10, 0));
        apps.add(info2);
        addDocs(docs, "APP-2026-008", true, newDocs);
        fees.add(new FeeRecord("APP-2026-008", 400000, true, "RCP-90008"));

        // ---- Renewal / Transfer / Amendment (Goal-2)
        LicenseApplication ren1 = changeApp("REN-2026-001", "OP-001", RequestType.RENEWAL, "LIC-2021-0001", 6,
                ApplicationStatus.SUBMITTED);
        ren1.setProposedExpiry(LocalDate.now().plusDays(20).plusYears(5));
        apps.add(ren1);
        addDocs(docs, "REN-2026-001", true, changeDocs);
        fees.add(new FeeRecord("REN-2026-001", 75000, true, "RCP-91001"));

        LicenseApplication ren2 = changeApp("REN-2026-002", "OP-002", RequestType.RENEWAL, "LIC-2020-0002", 15,
                ApplicationStatus.SUBMITTED);
        ren2.setProposedExpiry(LocalDate.now().minusDays(30).plusYears(5));
        apps.add(ren2);
        addDocs(docs, "REN-2026-002", true, changeDocs);
        fees.add(new FeeRecord("REN-2026-002", 75000, false, ""));

        LicenseApplication trf = changeApp("TRF-2026-001", "OP-003", RequestType.TRANSFER, "LIC-2022-0003", 10,
                ApplicationStatus.SUBMITTED);
        trf.setTransfereeId("OP-004");
        apps.add(trf);
        addDocs(docs, "TRF-2026-001", true, changeDocs);
        fees.add(new FeeRecord("TRF-2026-001", 90000, true, "RCP-91003"));

        LicenseApplication amd = changeApp("AMD-2026-001", "OP-005", RequestType.AMENDMENT, "LIC-2023-0004", 5,
                ApplicationStatus.SUBMITTED);
        amd.setAmendmentField("Business Address");
        amd.setCurrentValue("3 GEC Circle, Chattogram");
        amd.setProposedValue("55 Khulshi Hills, Chattogram");
        apps.add(amd);
        addDocs(docs, "AMD-2026-001", true, changeDocs);
        fees.add(new FeeRecord("AMD-2026-001", 25000, true, "RCP-91004"));

        LicenseApplication ren3 = changeApp("REN-2026-003", "OP-006", RequestType.RENEWAL, "LIC-2021-0005", 35,
                ApplicationStatus.APPROVED);
        ren3.setProposedExpiry(LocalDate.now().plusMonths(2).plusYears(5));
        ren3.setAssignedOfficerId(OFFICER_ID);
        apps.add(ren3);
        addDocs(docs, "REN-2026-003", true, changeDocs);
        fees.add(new FeeRecord("REN-2026-003", 75000, true, "RCP-91005"));
        approvals.add(new ApprovalRecord("REN-2026-003", ApprovalStatus.APPROVED, "Licensing Committee", daysAgo(2)));

        Stores.APPLICATIONS.writeAll(apps);
        Stores.DOCUMENTS.writeAll(docs);
        Stores.FEES.writeAll(fees);
        Stores.APPROVALS.writeAll(approvals);

        ArrayList<StatusHistoryEntry> history = new ArrayList<>();
        for (LicenseApplication app : apps) {
            history.add(new StatusHistoryEntry(app.getRequestId(), "-", ApplicationStatus.SUBMITTED.getLabel(),
                    Stores.operatorName(app.getOperatorId()), "Request submitted",
                    app.getDateSubmitted().atTime(9, 30)));
            if (app.getStatus() == ApplicationStatus.APPROVED) {
                history.add(new StatusHistoryEntry(app.getRequestId(), "Pending Approval", "Approved",
                        "Licensing Committee", "Approved (U11-1)", daysAgo(2).atTime(11, 0)));
            }
        }
        Stores.HISTORY.writeAll(history);
    }

    private static void seedCompliance() {
        ArrayList<ComplianceRecord> list = new ArrayList<>();
        list.add(new WarningRecord("OP-001", daysAgo(200), "Late submission of quarterly report."));
        list.add(new WarningRecord("OP-002", daysAgo(400), "Service quality below the agreed threshold."));
        list.add(new WarningRecord("OP-002", daysAgo(120), "Unauthorised tariff change."));
        list.add(new ViolationReport("OP-002", daysAgo(60), "Unresolved interconnection billing violation.", false));
        list.add(new RepeatOffenderFlag("OP-005", daysAgo(90), "Repeated tower-site safety breaches."));
        list.add(new ViolationReport("OP-005", daysAgo(150), "Tower-site safety breach (closed).", true));
        Stores.COMPLIANCE.writeAll(list);
    }

    private static ComplaintCase complaint(String id, String citizen, String category, String op,
                                           ComplaintStatus status, String priority, int ageDays, String description,
                                           boolean needsReview) {
        ComplaintCase c = new ComplaintCase(id, citizen, category, op, status, priority, daysAgo(ageDays), description);
        c.setRequiresDivisionHeadReview(needsReview);
        c.getAttachments().add("bill_screenshot_" + id + ".png");
        c.getAttachments().add("sms_log_" + id + ".pdf");
        c.setInvestigationFindings("Investigation Officer confirmed the issue is genuine and the operator did not "
                + "resolve it within the SLA period of 7 days.");
        c.setEvidence("Call records, SMS log and operator reply dated " + daysAgo(ageDays - 2) + ".");
        c.getCommunicationHistory().add(daysAgo(ageDays) + ": Complaint registered by the citizen.");
        c.getCommunicationHistory().add(daysAgo(ageDays - 2) + ": Operator replied, citizen not satisfied.");
        c.getCommunicationHistory().add(daysAgo(Math.max(ageDays - 4, 1)) + ": Case escalated to Division Head.");
        return c;
    }

    private static void seedComplaints() {
        ArrayList<ComplaintCase> list = new ArrayList<>();
        list.add(complaint("TKT-1001", "Shamim Ahmed", "Billing Dispute", "OP-001", ComplaintStatus.ESCALATED, "High", 9,
                "Charged twice for the same data package in one month.", true));
        list.add(complaint("TKT-1002", "Tania Akter", "Poor Network Coverage", "OP-002", ComplaintStatus.ESCALATED, "Medium", 12,
                "No signal at home for three weeks despite repeated calls to the operator.", true));
        ComplaintCase locked = complaint("TKT-1003", "Rafiq Hasan", "Data Package Mis-selling", "OP-004",
                ComplaintStatus.ESCALATED, "High", 6, "Sold an expiring package as a validity-extended package.", true);
        locked.setLockedBy("EMP-DH-002");
        list.add(locked);
        list.add(complaint("TKT-1004", "Mitu Rani", "SIM Registration Issue", "OP-003", ComplaintStatus.CLOSED, "Low", 30,
                "SIM blocked after biometric re-registration.", false));
        list.add(complaint("TKT-1005", "Jahid Hossain", "Service Disconnection", "OP-005", ComplaintStatus.ESCALATED, "Medium", 4,
                "Internet disconnected without notice despite a paid bill.", true));
        list.add(complaint("TKT-1006", "Nadia Islam", "Roaming Charges", "OP-001", ComplaintStatus.CLOSED, "Low", 130,
                "Wrong roaming charges after a trip abroad.", false));
        list.add(complaint("TKT-1007", "Kabir Mia", "Overbilling", "OP-002", ComplaintStatus.ACTION_REQUIRED, "High", 40,
                "Billed for services that were never activated.", false));
        list.add(complaint("TKT-1008", "Sultana Parvin", "Overbilling", "OP-002", ComplaintStatus.ACTION_REQUIRED, "High", 20,
                "Charged a monthly fee after cancelling the plan.", false));
        Stores.COMPLAINTS.writeAll(list);

        ArrayList<ComplaintReviewRecord> reviews = new ArrayList<>();
        reviews.add(new ComplaintReviewRecord("CRV-9001", "TKT-1007", HEAD_ID, "Require Corrective Action",
                "Operator billed customer without activation.", "Refund the customer and confirm in writing.",
                daysAgo(20).atTime(11, 0)));
        reviews.add(new ComplaintReviewRecord("CRV-9002", "TKT-1008", HEAD_ID, "Require Corrective Action",
                "Fee charged after cancellation.", "Cancel the fee and refund the amount.", daysAgo(5).atTime(11, 0)));
        Stores.COMPLAINT_REVIEWS.writeAll(reviews);

        ArrayList<StatusHistoryEntry> history = new ArrayList<>();
        for (ComplaintCase c : list) {
            history.add(new StatusHistoryEntry(c.getTicketId(), "-", ComplaintStatus.OPEN.getLabel(),
                    c.getCitizenName(), "Complaint registered", c.getDateFiled().atTime(10, 0)));
            history.add(new StatusHistoryEntry(c.getTicketId(), "Open", "Escalated", "Complaint Investigation Officer",
                    "Escalated for Division Head review", c.getDateFiled().plusDays(3).atTime(14, 0)));
        }
        history.add(new StatusHistoryEntry("TKT-1004", "Escalated", "Closed", "Dr. Nasrin Sultana (Division Head)",
                "Findings approved", daysAgo(30).atTime(15, 0)));
        history.add(new StatusHistoryEntry("TKT-1006", "Escalated", "Closed", "Dr. Nasrin Sultana (Division Head)",
                "Findings approved", daysAgo(100).atTime(15, 0)));
        ArrayList<StatusHistoryEntry> existing = Stores.HISTORY.readAll();
        existing.addAll(history);
        Stores.HISTORY.writeAll(existing);
    }

    private static Project project(String id, String title, ProjectStatus status, int progress, boolean needsReview) {
        Project p = new Project(id, title, DIVISION, status, progress, daysAgo(200), LocalDate.now().plusDays(120),
                "Division project: " + title + ". Progress report submitted for Division Head review.");
        p.setRequiresDivisionHeadReview(needsReview);
        p.getDocuments().add("Progress_Report_" + id + ".pdf");
        p.getDocuments().add("Budget_Utilisation_" + id + ".xlsx");
        return p;
    }

    private static void seedProjects() {
        ArrayList<Project> list = new ArrayList<>();
        list.add(project("PRJ-2001", "Rural Broadband Expansion Monitoring", ProjectStatus.PENDING_REVIEW, 62, true));
        list.add(project("PRJ-2002", "Spectrum Utilisation Audit", ProjectStatus.PENDING_REVIEW, 45, true));
        list.add(project("PRJ-2003", "Consumer Complaint Portal Upgrade", ProjectStatus.PENDING_REVIEW, 80, true));
        list.add(project("PRJ-2004", "Quality-of-Service Benchmark Study", ProjectStatus.APPROVED, 100, false));
        list.get(1).requestExtension(LocalDate.now().plusDays(120).plusDays(60),
                "Spectrum measurement equipment was delivered late.");
        list.get(2).requestExtension(LocalDate.now().plusDays(120).plusDays(300),
                "Vendor change and re-procurement of the portal servers.");
        Stores.PROJECTS.writeAll(list);

        ArrayList<StatusHistoryEntry> history = Stores.HISTORY.readAll();
        for (Project p : list) {
            history.add(new StatusHistoryEntry(p.getProjectId(), "In Progress", p.getStatus().getLabel(),
                    "Project Team", "Progress report submitted", daysAgo(5).atTime(16, 0)));
        }
        Stores.HISTORY.writeAll(history);
    }
}
