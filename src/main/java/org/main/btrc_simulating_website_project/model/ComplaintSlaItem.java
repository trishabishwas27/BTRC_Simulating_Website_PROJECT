package org.main.btrc_simulating_website_project.model;

/** Calculated (not stored) waiting time of an escalated complaint against its review deadline (SLA). */
public class ComplaintSlaItem {
    private final ComplaintCase complaint;
    private final long daysWaiting;
    private final int slaDays;

    public ComplaintSlaItem(ComplaintCase complaint, long daysWaiting, int slaDays) {
        this.complaint = complaint;
        this.daysWaiting = daysWaiting;
        this.slaDays = slaDays;
    }

    public ComplaintCase getComplaint() { return complaint; }
    public long getDaysWaiting() { return daysWaiting; }
    public int getSlaDays() { return slaDays; }
    public boolean isOverdue() { return daysWaiting > slaDays; }
    public boolean isSeverelyOverdue() { return daysWaiting > slaDays * 2L; }
}
