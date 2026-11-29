package org.main.btrc_simulating_website_project.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Display formats shared by the views. */
public final class Formats {
    private static final DateTimeFormatter DATE_TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private Formats() { }

    public static String dateTime(LocalDateTime value) { return value == null ? "-" : value.format(DATE_TIME); }

    public static String date(LocalDate value) { return value == null ? "-" : value.toString(); }

    public static String text(String value) { return value == null || value.isBlank() ? "-" : value; }

    public static String yesNo(boolean value) { return value ? "Yes" : "No"; }
}
