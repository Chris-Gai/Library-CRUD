package com.evait.library.util;

import com.evait.library.model.Book;
import com.evait.library.model.Loan;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class CsvExporter {

    public Path exportBooks(List<Book> books, Path target) throws IOException {
        Files.createDirectories(target.getParent() != null ? target.getParent() : Path.of("."));
        try (BufferedWriter w = Files.newBufferedWriter(target)) {
            w.write("id,title,isbn,author_id,available\n");
            for (Book b : books) {
                w.write(String.format("%d,\"%s\",%s,%d,%b%n",
                        b.getId(), escape(b.getTitle()), b.getIsbn(), b.getAuthorId(), b.isAvailable()));
            }
        }
        return target;
    }

    public Path exportLoans(List<Loan> loans, Path target) throws IOException {
        Files.createDirectories(target.getParent() != null ? target.getParent() : Path.of("."));
        try (BufferedWriter w = Files.newBufferedWriter(target)) {
            w.write("id,book_id,borrower_name,loan_date,return_date\n");
            for (Loan l : loans) {
                w.write(String.format("%d,%d,\"%s\",%s,%s%n",
                        l.getId(), l.getBookId(), escape(l.getBorrowerName()),
                        l.getLoanDate(), l.getReturnDate() != null ? l.getReturnDate() : ""));
            }
        }
        return target;
    }

    private String escape(String value) {
        return value == null ? "" : value.replace("\"", "\"\"\"");
    }
}
