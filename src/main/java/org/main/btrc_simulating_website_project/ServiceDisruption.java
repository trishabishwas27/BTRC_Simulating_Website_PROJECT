package org.main.btrc_simulating_website_project;
import java.io.Serializable;

public class ServiceDisruption implements Serializable {

        private int getoutageId;
        private String region;
        private String operator;
        private String severity;
        private String status;

    public int getOutageId() {
        return outageId;
    }

    public String getRegion() {
        return region;
    }

    public String getOperator() {
        return operator;
    }

    public String getSeverity() {
        return severity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    @Override
    public String toString() {
        return "ServiceDisruptionOfficer{" +
                "outageId=" + outageId +
                ", region='" + region + '\'' +
                ", operator='" + operator + '\'' +
                ", severity='" + severity + '\'' +
                ", status='" + status + '\'' +
                '}';
    }

    public ServiceDisruption(int outageId, String region, String operator, String severity, String status) {
        this.outageId = outageId;
        this.region = region;
        this.operator = operator;
        this.severity = severity;
        this.status = status;









    }
}