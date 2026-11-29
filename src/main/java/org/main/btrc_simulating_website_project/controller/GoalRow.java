package org.main.btrc_simulating_website_project.controller;

import java.util.List;

/** One table row of a goal workspace: the text of the cells plus the model object it stands for. */
public class GoalRow {
    private final Object source;
    private final List<String> cells;

    public GoalRow(Object source, String... cells) {
        this.source = source;
        this.cells = List.of(cells);
    }

    public Object getSource() { return source; }
    public String getCell(int index) { return cells.get(index); }

    @SuppressWarnings("unchecked")
    public <T> T as() { return (T) source; }
}
