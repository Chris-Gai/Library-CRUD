package com.evait.library;

import com.evait.library.config.AppContext;
import com.evait.library.ui.ConsoleUtils;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AppContext ctx  = new AppContext(scanner);

        boolean running = true;
        while (running) {
            ConsoleUtils.printHeader("LIBRARY MANAGEMENT SYSTEM");
            System.out.println("  1. Authors");
            System.out.println("  2. Books");
            System.out.println("  3. Loans");
            System.out.println("  0. Exit");

            int choice = ConsoleUtils.readInt(scanner, "\n  Choose: ");
            try {
                switch (choice) {
                    case 1 -> ctx.getAuthorMenu().show();
                    case 2 -> ctx.getBookMenu().show();
                    case 3 -> ctx.getLoanMenu().show();
                    case 0 -> running = false;
                    default -> System.out.println("  Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("  Error: " + e.getMessage());
            }
        }

        ctx.getBackgroundTaskService().shutdown();
        scanner.close();
        System.out.println("\nGoodbye!");
    }
}
