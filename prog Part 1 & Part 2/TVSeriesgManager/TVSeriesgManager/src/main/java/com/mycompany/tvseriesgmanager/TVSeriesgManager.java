package com.mycompany.tvseriesgmanager;

import java.util.Scanner;

/**
 * Entry point for the TV Series Manager application.
 * Provides a simple console-based menu for users to:
 * - Capture new series
 * - Search, update, or delete series
 * - Print a report of all series
 * - Exit the application
 */
public class TVSeriesgManager {
    public static void main(String[] args) {
        Series seriesApp = new Series();
        Scanner scanner = new Scanner(System.in);

        // Initial prompt before showing the menu
        System.out.println("LATEST SERIES - 2025");
        System.out.println("********************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String choice = scanner.nextLine();

        // Exit immediately if user does not choose to launch the menu
        if (!choice.equals("1")) {
            System.out.println("Goodbye!");
            return;
        }

        // Main application menu loop
        while (true) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025.");
            System.out.println("(6) Exit Application.");
            System.out.print("Enter choice: ");

            String menuChoice = scanner.nextLine();

            // Handle user menu selection
            switch (menuChoice) {
                case "1":
                    seriesApp.CaptureSeries();
                    break;
                case "2":
                    seriesApp.SearchSeries();
                    break;
                case "3":
                    seriesApp.UpdateSeries();
                    break;
                case "4":
                    seriesApp.DeleteSeries();
                    break;
                case "5":
                    seriesApp.SeriesReport();
                    break;
                case "6":
                    seriesApp.ExitSeriesApplication();
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
