/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tvseriesgmanager;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    // Stores all series objects
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    // Scanner for reading user input from console
    private Scanner scanner = new Scanner(System.in);

    /**
     * Prints a message inside a decorative box of asterisks.
     * Used for clearer output formatting in the console.
     */
    private void printBox(String message) {
        String border = new String(new char[message.length() + 4]).replace("\0", "*");
        System.out.println(border);
        System.out.println("* " + message + " *");
        System.out.println(border);
    }

    /**
     * Allows the user to capture (create) a new TV series.
     * Prompts the user for ID, name, age restriction, and number of episodes.
     * Validates numeric inputs and saves the new series to the list.
     */
    public void CaptureSeries() {
        printBox("CAPTURE A NEW SERIES");
        System.out.print("Enter Series ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Series Name: ");
        String name = scanner.nextLine();

        // Validate age restriction input (2 - 18)
        int age;
        while (true) {
            System.out.print("Enter Age Restriction (2 - 18): ");
            String ageInput = scanner.nextLine();
            try {
                age = Integer.parseInt(ageInput);
                if (age >= 2 && age <= 18) break;
                else System.out.println("Invalid age! Must be between 2 and 18.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Numbers only.");
            }
        }

        // Validate number of episodes input (> 0)
        int episodes;
        while (true) {
            System.out.print("Enter Number of Episodes: ");
            String epInput = scanner.nextLine();
            try {
                episodes = Integer.parseInt(epInput);
                if (episodes > 0) break;
                else System.out.println("Invalid! Must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Numbers only.");
            }
        }

        // Save the new series
        seriesList.add(new SeriesModel(id, name, age, episodes));
        printBox("Series successfully saved!");
    }

    /**
     * Searches for a series by ID entered by the user.
     * Displays the series details if found, otherwise notifies the user.
     */
    public void SearchSeries() {
        printBox("SEARCH FOR A SERIES");
        System.out.print("Enter Series ID to search: ");
        String id = scanner.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.println("\n=== SERIES FOUND ===");
                System.out.println(s);
                return;
            }
        }
        System.out.println("\nNo series found with ID: " + id);
    }

    /**
     * Updates the details of a series identified by ID.
     * Prompts the user for new name, age restriction, and number of episodes.
     * Validates inputs and updates the series if found.
     */
    public void UpdateSeries() {
        printBox("UPDATE SERIES");
        System.out.print("Enter Series ID to update: ");
        String id = scanner.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Enter new Series Name: ");
                s.SeriesName = scanner.nextLine();

                // Validate new age restriction
                int age;
                while (true) {
                    System.out.print("Enter new Age Restriction (2 - 18): ");
                    String ageInput = scanner.nextLine();
                    try {
                        age = Integer.parseInt(ageInput);
                        if (age >= 2 && age <= 18) break;
                        else System.out.println("Invalid age! Must be between 2 and 18.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Numbers only.");
                    }
                }
                s.SeriesAge = age;

                // Validate new number of episodes
                int episodes;
                while (true) {
                    System.out.print("Enter new Number of Episodes: ");
                    String epInput = scanner.nextLine();
                    try {
                        episodes = Integer.parseInt(epInput);
                        if (episodes > 0) break;
                        else System.out.println("Invalid! Must be greater than 0.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Numbers only.");
                    }
                }
                s.SeriesNumberOfEpisodes = episodes;

                printBox("Series updated successfully!");
                return;
            }
        }
        System.out.println("No series found with ID: " + id);
    }

    /**
     * Deletes a series from the list based on ID entered by the user.
     * Asks for confirmation before deletion.
     */
    public void DeleteSeries() {
        printBox("DELETE SERIES");
        System.out.print("Enter Series ID to delete: ");
        String id = scanner.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Are you sure you want to delete this series? (Y/N): ");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("Y")) {
                    seriesList.remove(s);
                    printBox("Series deleted successfully!");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                return;
            }
        }
        System.out.println("No series found with ID: " + id);
    }

    /**
     * Generates a simple report of all stored series.
     * If the list is empty, notifies the user.
     */
    public void SeriesReport() {
        printBox("LATEST SERIES REPORT - 2025");
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
        } else {
            for (SeriesModel s : seriesList) {
                System.out.println(s);
                System.out.println("-----------------------------");
            }
        }
    }

    /**
     * Exits the application with a message.
     */
    public void ExitSeriesApplication() {
        printBox("EXITING APPLICATION");
        System.exit(0);
    }

    // ---------- Utility Methods (Programmatic Access, Not Console-Based) ----------

    /**
     * Adds a new series object directly to the list (bypasses user input).
     */
    public void addSeries(SeriesModel series) {
        seriesList.add(series);
    }

    /**
     * Searches for a series by ID and returns the object if found, otherwise null.
     */
    public SeriesModel searchSeriesById(String id) {
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    /**
     * Updates a series by ID using new values provided directly.
     * Returns true if successful, false if the series was not found.
     */
    public boolean updateSeriesById(String id, String newName, int newAge, int newEpisodes) {
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                s.SeriesName = newName;
                s.SeriesAge = newAge;
                s.SeriesNumberOfEpisodes = newEpisodes;
                return true;
            }
        }
        return false;
    }

    /**
     * Deletes a series from the list by ID (no confirmation).
     * Returns true if deleted, false if not found.
     */
    public boolean deleteSeriesById(String id) {
        return seriesList.removeIf(s -> s.SeriesId.equalsIgnoreCase(id));
    }

    /**
     * Checks if the given age is valid (between 2 and 18).
     */
    public boolean isValidAge(int age) {
        return age >= 2 && age <= 18;
    }
}
