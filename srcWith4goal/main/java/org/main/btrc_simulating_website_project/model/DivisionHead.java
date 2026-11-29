package org.main.btrc_simulating_website_project.model;

/** User-8: Division Head. */
public class DivisionHead extends Employee {
    private static final long serialVersionUID = 1L;

    private String divisionName;

    public DivisionHead(String userId, String fullName, String email, String phone, String divisionName) {
        super(userId, fullName, email, phone, "Division Head", divisionName);
        this.divisionName = divisionName;
    }

    public String getDivisionName() { return divisionName; }
    public void setDivisionName(String divisionName) { this.divisionName = divisionName; }

    @Override
    public String getRoleName() { return "Division Head"; }
}
