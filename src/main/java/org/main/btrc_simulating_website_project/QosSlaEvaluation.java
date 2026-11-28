package org.main.btrc_simulating_website_project;

import java.io.Serializable;

public class QosSlaEvaluation implements Serializable {
    private String outageId;
    private String operator;
    private String excessDowntime;
    private String causeCategory;
    private String exemptionCheck;
    private String slaVerdict;
    private String evaluationRemarks;

    public QosSlaEvaluation(String outageId, String operator, String excessDowntime, String causeCategory,
                            String exemptionCheck, String slaVerdict, String evaluationRemarks) {
        this.outageId = outageId;
        this.operator = operator;
        this.excessDowntime = excessDowntime;
        this.causeCategory = causeCategory;
        this.exemptionCheck = exemptionCheck;
        this.slaVerdict = slaVerdict;
        this.evaluationRemarks = evaluationRemarks;
    }

    public String getOutageId() { return outageId; }
    public String getOperator() { return operator; }
    public String getExcessDowntime() { return excessDowntime; }
    public String getCauseCategory() { return causeCategory; }
    public String getExemptionCheck() { return exemptionCheck; }
    public String getSlaVerdict() { return slaVerdict; }
    public String getEvaluationRemarks() { return evaluationRemarks; }
}