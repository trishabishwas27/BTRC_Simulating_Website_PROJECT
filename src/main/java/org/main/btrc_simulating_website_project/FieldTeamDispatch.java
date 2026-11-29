package org.main.btrc_simulating_website_project;

import java.time.LocalDate;

public final class FieldTeamDispatch extends BtrcRecord {
    private static final long serialVersionUID = 1L;

    private String deploymentId;
    private String triggerType;
    private String linkedReferenceId;
    private String taskType;
    private String priority;
    private Location location;
    private String fieldTeam;
    private String equipment;
    private DateRange schedule;
    private String instructions;
    private String status;


    public FieldTeamDispatch(String deploymentId, String triggerType, String linkedReferenceId, String taskType,
                             String priority, String division, String district, String upazila, String fieldTeam,
                             String equipment, LocalDate scheduledStart, LocalDate scheduledEnd,
                             String instructions, String status) {
        super(deploymentId);
        this.deploymentId = deploymentId;
        this.triggerType = triggerType;
        this.linkedReferenceId = linkedReferenceId;
        this.taskType = taskType;
        this.priority = priority;
        this.location = new Location(division, district, upazila);
        this.fieldTeam = fieldTeam;
        this.equipment = equipment;
        this.schedule = new DateRange(scheduledStart, scheduledEnd);
        this.instructions = instructions;
        this.status = status;
    }

    public String getDeploymentId() { return deploymentId; }
    public String getTriggerType() { return triggerType; }
    public String getLinkedReferenceId() { return linkedReferenceId; }
    public String getTaskType() { return taskType; }
    public String getPriority() { return priority; }
    public Location getLocation() { return location; }
    public String getDivision() { return location.getDivision(); }
    public String getDistrict() { return location.getDistrict(); }
    public String getUpazila() { return location.getUpazila(); }
    public String getFieldTeam() { return fieldTeam; }
    public String getEquipment() { return equipment; }
    public DateRange getSchedule() { return schedule; }
    public LocalDate getScheduledStart() { return schedule.getStart(); }
    public LocalDate getScheduledEnd() { return schedule.getEnd(); }
    public String getInstructions() { return instructions; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String getRecordSummary() {
        return "Field Dispatch | " + deploymentId + " | Team: " + fieldTeam + " | Status: " + status;
    }
}
