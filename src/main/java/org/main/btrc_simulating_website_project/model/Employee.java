package org.main.btrc_simulating_website_project.model;

/** A BTRC employee (userType = EMPLOYEE). Never instantiated directly. */
public abstract class Employee extends BtrcUser {
    private static final long serialVersionUID = 1L;

    private String designation;
    private String department;

    protected Employee(String userId, String fullName, String email, String phone,
                       String designation, String department) {
        super(userId, fullName, email, phone);
        this.designation = designation;
        this.department = department;
    }

    public String getDesignation() { return designation; }
    public String getDepartment() { return department; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setDepartment(String department) { this.department = department; }
}
