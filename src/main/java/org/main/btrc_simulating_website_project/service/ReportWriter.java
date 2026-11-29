package org.main.btrc_simulating_website_project.service;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/** Exports a report as a readable text file into the "reports" folder. */
public final class ReportWriter {
    private static final Path REPORT_DIR = Paths.get("reports");

    private ReportWriter() { }

    public static Path write(String fileBaseName, String title, List<String> headers, List<String[]> rows) {
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path file = REPORT_DIR.resolve(fileBaseName + "_" + stamp + ".txt");
        try {
            Files.createDirectories(REPORT_DIR);
            try (PrintWriter out = new PrintWriter(file.toFile(), "UTF-8")) {
                out.println(title);
                out.println("Generated: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                out.println();
                out.println(String.join(" | ", headers));
                out.println("-".repeat(70));
                for (String[] row : rows) {
                    out.println(String.join(" | ", row));
                }
            }
        } catch (IOException e) {
            throw new StorageException("Could not write the report " + file, e);
        }
        return file;
    }
}
