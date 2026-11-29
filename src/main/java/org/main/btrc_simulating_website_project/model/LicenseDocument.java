package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;

/** Supporting document of a request with its verification status (data owned by U4-3). */
public class LicenseDocument implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final String VERIFIED = "Verified";
    public static final String PENDING = "Pending";
    public static final String REJECTED = "Rejected";

    private final String documentId;   // {PF}
    private final String requestId;    // {FF}
    private final String documentName;
    private final boolean mandatory;
    private String verificationStatus;

    public LicenseDocument(String documentId, String requestId, String documentName,
                           boolean mandatory, String verificationStatus) {
        this.documentId = documentId;
        this.requestId = requestId;
        this.documentName = documentName;
        this.mandatory = mandatory;
        this.verificationStatus = verificationStatus;
    }

    public String getDocumentId() { return documentId; }
    public String getRequestId() { return requestId; }
    public String getDocumentName() { return documentName; }
    public boolean isMandatory() { return mandatory; }
    public String getVerificationStatus() { return verificationStatus; }
    public boolean isVerified() { return VERIFIED.equals(verificationStatus); }
}
