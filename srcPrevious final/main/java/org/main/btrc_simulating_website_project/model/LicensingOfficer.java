package org.main.btrc_simulating_website_project.model;

/** User-7: Licensing Officer. */
public class LicensingOfficer extends Employee {
    private static final long serialVersionUID = 1L;

    public LicensingOfficer(String userId, String fullName, String email, String phone, String department) {
        super(userId, fullName, email, phone, "Licensing Officer", department);
    }

    @Override
    public String getRoleName() { return "Licensing Officer"; }
}
