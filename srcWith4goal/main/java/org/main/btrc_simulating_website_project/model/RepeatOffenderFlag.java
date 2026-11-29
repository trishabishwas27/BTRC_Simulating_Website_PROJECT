package org.main.btrc_simulating_website_project.model;

import java.time.LocalDate;

/** Flag raised against a repeat offender (U3-7 Repeat-Offender Flagging). */
public class RepeatOffenderFlag extends ComplianceRecord {
    private static final long serialVersionUID = 1L;

    public RepeatOffenderFlag(String operatorId, LocalDate recordDate, String description) {
        super(operatorId, recordDate, description);
    }

    @Override
    public String getSource() { return "U3-7 Repeat-Offender Flag"; }
}
