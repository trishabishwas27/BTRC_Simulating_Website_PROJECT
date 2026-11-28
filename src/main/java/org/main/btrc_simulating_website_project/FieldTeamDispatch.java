package org.main.btrc_simulating_website_project;

import java.io.Serializable;
import java.time.LocalDate;

public class FieldTeamDispatch implements Serializable {
    private String deploymentId;
    private String triggerType;
    private String linkedReferenceId;
    private String taskType;
    private String priority;
    private String division;
    private String district;
    private String upazila;
    private String fieldTeam;
    private String equipment;
    private LocalDate scheduledStart;
    private LocalDate scheduledEnd;
    private String instructions;
    private String status;

    public FieldTeamDispatch(String deploymentId, String triggerType, String linkedReferenceId, String taskType,
                             String priority, String division, String district, String upazila, String fieldTeam,
                             String equipment, LocalDate scheduledStart, LocalDate scheduledEnd,
                             String instructions, String status) {
        this.deploymentId = deploymentId;
        this.triggerType = triggerType;
        this.linkedReferenceId = linkedReferenceId;
        this.taskType = taskType;
        this.priority = priority;
        this.division = division;
        this.district = district;
        this.upazila = upazila;
        this.fieldTeam = fieldTeam;
        this.equipment = equipment;
        this.scheduledStart = scheduledStart;
        this.scheduledEnd = scheduledEnd;
        this.instructions = instructions;
        this.status = status;
    }

    public String getDeploymentId() { return deploymentId; }
    public String getTriggerType() { return triggerType; }
    public String getLinkedReferenceId() { return linkedReferenceId; }
    public String getTaskType() { return taskType; }
    public String getPriority() { return priority; }
    public String getDivision() { return division; }
    public String getDistrict() { return district; }
    public String getUpazila() { return upazila; }
    public String getFieldTeam() { return fieldTeam; }
    public String getEquipment() { return equipment; }
    public LocalDate getScheduledStart() { return scheduledStart; }
    public LocalDate getScheduledEnd() { return scheduledEnd; }
    public String getInstructions() { return instructions; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}
