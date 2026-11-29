package org.main.btrc_simulating_website_project.service;

import org.main.btrc_simulating_website_project.model.ApprovalRecord;
import org.main.btrc_simulating_website_project.model.AuditLogEntry;
import org.main.btrc_simulating_website_project.model.BackgroundRecord;
import org.main.btrc_simulating_website_project.model.BtrcUser;
import org.main.btrc_simulating_website_project.model.ComplaintCase;
import org.main.btrc_simulating_website_project.model.ComplaintReviewRecord;
import org.main.btrc_simulating_website_project.model.ComplianceRecord;
import org.main.btrc_simulating_website_project.model.DecisionRecord;
import org.main.btrc_simulating_website_project.model.FeeRecord;
import org.main.btrc_simulating_website_project.model.LicenseApplication;
import org.main.btrc_simulating_website_project.model.LicenseDocument;
import org.main.btrc_simulating_website_project.model.LicenseRegistryRecord;
import org.main.btrc_simulating_website_project.model.NotificationRecord;
import org.main.btrc_simulating_website_project.model.Operator;
import org.main.btrc_simulating_website_project.model.Project;
import org.main.btrc_simulating_website_project.model.ProjectReviewRecord;
import org.main.btrc_simulating_website_project.model.StatusHistoryEntry;

/** One FileStore per kind of application data (the data files of the application). */
public final class Stores {
    public static final FileStore<BtrcUser> USERS = new FileStore<>("users");
    public static final FileStore<Operator> OPERATORS = new FileStore<>("operators");
    public static final FileStore<LicenseApplication> APPLICATIONS = new FileStore<>("license_applications");
    public static final FileStore<LicenseDocument> DOCUMENTS = new FileStore<>("license_documents");
    public static final FileStore<BackgroundRecord> BACKGROUNDS = new FileStore<>("background_records");
    public static final FileStore<FeeRecord> FEES = new FileStore<>("fee_records");
    public static final FileStore<ApprovalRecord> APPROVALS = new FileStore<>("approval_records");
    public static final FileStore<LicenseRegistryRecord> LICENSES = new FileStore<>("license_registry");
    public static final FileStore<ComplianceRecord> COMPLIANCE = new FileStore<>("compliance_records");
    public static final FileStore<DecisionRecord> DECISIONS = new FileStore<>("license_decisions");
    public static final FileStore<StatusHistoryEntry> HISTORY = new FileStore<>("status_history");
    public static final FileStore<AuditLogEntry> AUDIT = new FileStore<>("audit_log");
    public static final FileStore<NotificationRecord> NOTIFICATIONS = new FileStore<>("notifications");
    public static final FileStore<ComplaintCase> COMPLAINTS = new FileStore<>("complaint_cases");
    public static final FileStore<ComplaintReviewRecord> COMPLAINT_REVIEWS = new FileStore<>("complaint_reviews");
    public static final FileStore<Project> PROJECTS = new FileStore<>("projects");
    public static final FileStore<ProjectReviewRecord> PROJECT_REVIEWS = new FileStore<>("project_reviews");

    private Stores() { }

    /** Display name of an operator from its id. */
    public static String operatorName(String operatorId) {
        if (operatorId == null) {
            return "-";
        }
        for (Operator op : OPERATORS.readAll()) {
            if (op.getOperatorId().equals(operatorId)) {
                return op.getName();
            }
        }
        return operatorId;
    }

    public static Operator findOperator(String operatorId) {
        for (Operator op : OPERATORS.readAll()) {
            if (op.getOperatorId().equals(operatorId)) {
                return op;
            }
        }
        return null;
    }
}
