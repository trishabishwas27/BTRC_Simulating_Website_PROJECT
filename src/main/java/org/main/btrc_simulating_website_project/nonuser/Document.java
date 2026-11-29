package org.main.btrc_simulating_website_project.nonuser;

import java.io.Serializable;
import java.time.LocalDate;

// Parent of every record saved by this part of the project.
// It is abstract, so we never create a plain Document object.
// It implements Serializable, so all the child classes can be saved in a binary file.
public abstract class Document implements Serializable {
    private LocalDate dateGenerated;
    private int generatedBy;        // ID of the user who created the record

    public Document(LocalDate dateGenerated, int generatedBy) {
        this.dateGenerated = dateGenerated;
        this.generatedBy = generatedBy;
    }

    public LocalDate getDateGenerated() {
        return dateGenerated;
    }

    // used by the tables (text of the date)
    public String getDateText() {
        return dateGenerated.toString();
    }

    public int getGeneratedBy() {
        return generatedBy;
    }

    // every child class must say what kind of document it is
    public abstract String getDocumentType();
}
