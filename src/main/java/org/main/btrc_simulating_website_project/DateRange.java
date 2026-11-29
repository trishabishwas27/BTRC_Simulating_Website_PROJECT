package org.main.btrc_simulating_website_project;

import java.io.Serializable;
import java.time.LocalDate;


public final class DateRange implements Serializable {
    private static final long serialVersionUID = 1L;

    private final LocalDate start;
    private final LocalDate end;

    public DateRange(LocalDate start, LocalDate end) {
        if (start != null && end != null && end.isBefore(start)) {
            throw new IllegalArgumentException("End date is before start date");
        }
        this.start = start;
        this.end = end;
    }

    public LocalDate getStart() { return start; }
    public LocalDate getEnd() { return end; }

    @Override
    public String toString() {
        return start + " to " + end;
    }
}
