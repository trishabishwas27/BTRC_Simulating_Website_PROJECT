package org.main.btrc_simulating_website_project;

import java.io.Serializable;

public class UserAccount implements Serializable {
    private String userId;
    private String fullName;
    private String userType;
    private String role;
    private String status;

    public UserAccount(String userId, String fullName, String userType, String role, String status) {
        this.userId = userId;
        this.fullName = fullName;
        this.userType = userType;
        this.role = role;
        this.status = status;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
