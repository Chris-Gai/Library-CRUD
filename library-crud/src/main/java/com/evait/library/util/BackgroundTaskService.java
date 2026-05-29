package com.evait.library.util;

import com.evait.library.model.Book;
import com.evait.library.model.Loan;

import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.*;
import java.util.function.Supplier;

public class BackgroundTaskService {

    private static final DateTimeFormatter STAMP = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
    private final ScheduledExecutorService executor = Executors.newScheduledThreadPool(2);
    private final CsvExporter csvExporter = new CsvExporter();

    public void exportBooksAsync(List<Book> books) {
        String filename = "exports/books_" + LocalDateTime.now().format(STAMP) + ".csv";
        System.out.println("[Background] Book export queued -> " + filename);
        executor.submit(() -> {
            try {
                csvExporter.exportBooks(books, Paths.get(filename));
                System.out.println("\n[Background] Export complete: " + filename);
            } catch (Exception e) {
                System.err.println("\n[Background] Export failed: " + e.getMessage());
            }
        });
    }

    public void exportLoansAsync(List<Loan> loans) {
        String filename = "exports/loans_" + LocalDateTime.now().format(STAMP) + ".csv";
        System.out.println("[Background] Loan export queued -> " + filename);
        executor.submit(() -> {
            try {
                csvExporter.exportLoans(loans, Paths.get(filename));
                System.out.println("\n[Background] Export complete: " + filename);
            } catch (Exception e) {
                System.err.println("\n[Background] Export failed: " + e.getMessage());
            }
        });
    }

    public void scheduleBookBackup(Supplier<List<Book>> bookSupplier, long intervalMinutes) {
        executor.scheduleAtFixedRate(() -> {
            try {
                String filename = "exports/backup_" + LocalDateTime.now().format(STAMP) + ".csv";
                csvExporter.exportBooks(bookSupplier.get(), Paths.get(filename));
                System.out.println("\n[AutoBackup] Backed up to " + filename);
            } catch (Exception e) {
                System.err.println("\n[AutoBackup] Failed: " + e.getMessage());
            }
        }, intervalMinutes, intervalMinutes, TimeUnit.MINUTES);
    }

    public void shutdown() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) executor.shutdownNow();
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
