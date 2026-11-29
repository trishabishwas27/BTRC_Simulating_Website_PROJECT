package org.main.btrc_simulating_website_project.model;

import java.io.Serializable;

/** Super class of every BTRC application user (is-a relationship root). */
public abstract class BtrcUser implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String userId;       // {PF}
    private String fullName;
    private String email;
    private String phone;

    protected BtrcUser(String userId, String fullName, String email, String phone) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
    }

    public String getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }

    /** Role name used in the audit trail and on dashboards. */
    public abstract String getRoleName();
}
