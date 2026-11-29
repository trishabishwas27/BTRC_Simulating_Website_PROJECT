package org.main.btrc_simulating_website_project.model;

/** Calculated (not stored) complaint figures of one operator. */
public class OperatorComplaintStats {
    private final String operatorId;
    private final String operatorName;
    private final int total;
    private final int active;
    private final int highPriority;
    private final int closed;

    public OperatorComplaintStats(String operatorId, String operatorName, int total, int active,
                                  int highPriority, int closed) {
        this.operatorId = operatorId;
        this.operatorName = operatorName;
        this.total = total;
        this.active = active;
        this.highPriority = highPriority;
        this.closed = closed;
    }

    public String getOperatorId() { return operatorId; }
    public String getOperatorName() { return operatorName; }
    public int getTotal() { return total; }
    public int getActive() { return active; }
    public int getHighPriority() { return highPriority; }
    public int getClosed() { return closed; }
}
