package org.main.btrc_simulating_website_project;


public final class QosSlaEvaluation extends BtrcRecord {
    private static final long serialVersionUID = 1L;

    private String outageId;
    private String excessDowntime;
    private String causeCategory;
    private String exemptionCheck;
    private String slaVerdict;
    private String evaluationRemarks;

    public QosSlaEvaluation(String outageId, String operator, String excessDowntime, String causeCategory,
                            String exemptionCheck, String slaVerdict, String evaluationRemarks) {
        super(outageId, operator);
        this.outageId = outageId;
        this.excessDowntime = excessDowntime;
        this.causeCategory = causeCategory;
        this.exemptionCheck = exemptionCheck;
        this.slaVerdict = slaVerdict;
        this.evaluationRemarks = evaluationRemarks;
    }

    public String getOutageId() { return outageId; }
    public String getExcessDowntime() { return excessDowntime; }
    public String getCauseCategory() { return causeCategory; }
    public String getExemptionCheck() { return exemptionCheck; }
    public String getSlaVerdict() { return slaVerdict; }
    public String getEvaluationRemarks() { return evaluationRemarks; }

    @Override
    public String getRecordSummary() {
        return "QoS/SLA | Outage: " + outageId + " | Verdict: " + slaVerdict;
    }
}
