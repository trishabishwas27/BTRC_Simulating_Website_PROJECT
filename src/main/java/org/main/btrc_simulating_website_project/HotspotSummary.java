package org.main.btrc_simulating_website_project;

public class HotspotSummary {
    private String area;
    private int outageCount;
    private String downtimeHours;
    private String affectedUsers;
    private String hotspotStatus;

    public HotspotSummary(String area, int outageCount, String downtimeHours, String affectedUsers, String hotspotStatus) {
        this.area = area;
        this.outageCount = outageCount;
        this.downtimeHours = downtimeHours;
        this.affectedUsers = affectedUsers;
        this.hotspotStatus = hotspotStatus;
    }

    public String getArea() { return area; }
    public int getOutageCount() { return outageCount; }
    public String getDowntimeHours() { return downtimeHours; }
    public String getAffectedUsers() { return affectedUsers; }
    public String getHotspotStatus() { return hotspotStatus; }
}
