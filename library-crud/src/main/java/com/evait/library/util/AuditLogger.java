package com.evait.library.util;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class AuditLogger {

    private static final Path LOG_PATH = Paths.get("audit.log");
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private AuditLogger() {}

    public static synchronized void log(String action, String detail) {
        String line = String.format("[%s] %-8s %s%n", LocalDateTime.now().format(FMT), action, detail);
        try (BufferedWriter w = Files.newBufferedWriter(LOG_PATH, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            w.write(line);
        } catch (IOException e) {
            System.err.println("Could not write to audit.log: " + e.getMessage());
        }
    }

    public static void created(String entity, Object id) { log("CREATE", entity + " id=" + id); }
    public static void updated(String entity, Object id) { log("UPDATE", entity + " id=" + id); }
    public static void deleted(String entity, Object id) { log("DELETE", entity + " id=" + id); }
}
