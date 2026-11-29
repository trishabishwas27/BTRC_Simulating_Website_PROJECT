package org.main.btrc_simulating_website_project;

import java.io.Serializable;

public class UserAccountRecord implements Serializable {
    private int userId;
    private String fullName;
    private String userType;
    private String role;
    private String email;
    private String status;
    private String mobileRemarks;

    public UserAccountRecord() {
    }

    public UserAccountRecord(int userId, String fullName, String userType, String role, String email, String status, String mobileRemarks) {
        this.userId = userId;
        this.fullName = fullName;
        this.userType = userType;
        this.role = role;
        this.email = email;
        this.status = status;
        this.mobileRemarks = mobileRemarks;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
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
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public String getMobileRemarks() {
        return mobileRemarks;
    }

    public void setMobileRemarks(String mobileRemarks) {
        this.mobileRemarks = mobileRemarks;
    }

    @Override
    public String toString() {
        return "UserAccountRecord{" +
                "userId=" + userId +
                ", fullName=" + fullName +
                ", userType=" + userType +
                ", role=" + role +
                ", email=" + email +
                ", status=" + status +
                ", mobileRemarks=" + mobileRemarks +
                '}';
    }
}
