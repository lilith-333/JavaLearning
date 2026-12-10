package com.training.day03;

import java.util.Scanner;

/**
 * Processes customs declarations and their merchandise records.
 * Validates user input, calculates estimated customs duties,
 * and generates declaration-level and global reports.
 * <p>
 * Uses simplified fictional customs rules for training purposes.
 */

public class CustomsDeclarationManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- CUSTOMS DECLARATION MANAGEMENT ---");

        // Validate the number of declarations
        int declarationCount;
        do {
            System.out.println("Enter number of declarations: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Error: Number of declarations must be an integer.");
                scanner.nextLine();
                System.out.println("Enter number of declarations again: ");
            }
            declarationCount = scanner.nextInt();

            if (declarationCount < 1) {
                System.out.println("Error: Number of declarations should be at least 1. ");
                scanner.nextLine();
            }
        } while (declarationCount < 1);

        // Initialize global accumulators
        int totalItemCount = 0;
        double globalTotalValue = 0;
        double globalTotalDuty = 0;

        // Process each customs declaration
        scanner.nextLine();
        for (int declarationIndex = 1; declarationIndex <= declarationCount; declarationIndex++) {

            // Collect and validate declaration information
            System.out.printf("%nDeclaration n°%d %n", declarationIndex);

            System.out.println("Enter declaration reference: ");
            String declarationReference = scanner.nextLine().trim();
            while (declarationReference.isEmpty()) {
                System.out.println("Error: Declaration reference must not be empty.");
                System.out.println("Enter declaration reference again: ");
                declarationReference = scanner.nextLine().trim();
            }

            System.out.println("Enter economic operator name: ");
            String operatorName = scanner.nextLine().trim();
            while (operatorName.isEmpty()) {
                System.out.println("Error: Economic operator name must not be empty.");
                System.out.println("Enter Economic operator name again: ");
                operatorName = scanner.nextLine().trim();
            }

            // Validate the number of merchandise records
            int itemCount;
            do {
                System.out.println("Enter number of merchandise items: ");
                while (!scanner.hasNextInt()) {
                    System.out.println("Error: Number of merchandise items must be an integer.");
                    scanner.nextLine();
                    System.out.println("Enter number of merchandise items again: ");
                }
                itemCount = scanner.nextInt();

                if (itemCount < 1) {
                    System.out.println("Error: Number of merchandise items should be at least 1. ");
                    scanner.nextLine();
                }
            } while (itemCount < 1);
            scanner.nextLine();

            // Initialize declaration accumulators
            double declarationTotalValue = 0;
            double declarationTotalDuty = 0;

            // Process each merchandise record
            for (int itemIndex = 1; itemIndex <= itemCount; itemIndex++) {

                // Collect and validate merchandise information
                System.out.printf("%n--- Merchandise item n°%d ---%n", itemIndex);

                System.out.println("Enter item name: ");
                String itemName = scanner.nextLine().trim();
                while (itemName.isEmpty()) {
                    System.out.println("Error: Item name must not be empty.");
                    System.out.println("Enter item name again: ");
                    itemName = scanner.nextLine().trim();
                }

                int quantity;
                do {
                    System.out.println("Enter quantity: ");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Error: Quantity must be an integer.");
                        scanner.nextLine();
                        System.out.println("Enter quantity again: ");
                    }
                    quantity = scanner.nextInt();

                    if (quantity < 1) {
                        System.out.println("Error: Quantity should be at least 1. ");
                        scanner.nextLine();
                    }
                } while (quantity < 1);
                scanner.nextLine();

                double unitValue;
                do {
                    System.out.println("Enter unit value: ");
                    while (!scanner.hasNextDouble()) {
                        System.out.println("Error: Unit value must be a numeric value.");
                        scanner.nextLine();
                        System.out.println("Enter unit value again: ");
                    }
                    unitValue = scanner.nextDouble();

                    if (unitValue <= 0 || !Double.isFinite(unitValue)) {
                        scanner.nextLine();
                    }
                } while (unitValue <= 0 || !Double.isFinite(unitValue));
                scanner.nextLine();

                // Validate merchandise category
                int categoryCode;
                do {
                    String categoryList = """
                            --- Merchandise categories ---
                            1. Electronics"
                            2. Textiles
                            3. Other merchandise
                            """;
                    System.out.println(categoryList);
                    System.out.println("Enter merchandise category code: ");

                    while (!scanner.hasNextInt()) {
                        System.out.println("Error: Merchandise category code must be an integer.");
                        scanner.nextLine();
                        System.out.println("Enter merchandise category code again: ");
                    }
                    categoryCode = scanner.nextInt();

                    if (categoryCode < 1 || categoryCode > 3) {
                        System.out.println("Error: Merchandise category code must be 1, 2 or 3.");
                        scanner.nextLine();
                    }
                } while (categoryCode < 1 || categoryCode > 3);
                scanner.nextLine();

                // Determine category name and duty rate
                String categoryName;
                double dutyRate;
                switch (categoryCode) {
                    case 1 -> {
                        categoryName = "Electronics";
                        dutyRate = 0.10;
                    }
                    case 2 -> {
                        categoryName = "Textiles";
                        dutyRate = 0.20;
                    }
                    case 3 -> {
                        categoryName = "Other merchandise";
                        dutyRate = 0.05;
                    }
                    default -> {
                        categoryName = "";
                        dutyRate = 0.00;
                    }
                }

                // Calculate merchandise value and estimated duty
                double itemValue = unitValue * quantity;
                double estimatedDuty = itemValue * dutyRate;

                // Update declaration totals
                declarationTotalValue += itemValue;
                declarationTotalDuty += estimatedDuty;

                // Display merchandise report
                System.out.printf("%n--- MERCHANDISE REPORT n°%d ---%n", itemIndex);
                System.out.println("Merchandise name: " + itemName);
                System.out.println("Quantity: " + quantity);
                System.out.printf("Unit value: %.2f DH%n", unitValue);
                System.out.println("Category: " + categoryName);
                System.out.printf("Customs duty rate: %.2f%%%n", dutyRate * 100);
                System.out.printf("Merchandise value: %.2f DH%n", itemValue);
                System.out.printf("Estimated customs  duty: %.2f DH%n", estimatedDuty);
            }

            // Update global totals
            totalItemCount += itemCount;
            globalTotalValue += declarationTotalValue;
            globalTotalDuty += declarationTotalDuty;
            double declarationTotalAmount = declarationTotalDuty + declarationTotalValue;

            // Display declaration report
            System.out.println("\n\n========================================");
            System.out.printf("          Declaration n°%d %n", declarationIndex);
            System.out.println("========================================");
            System.out.println("Declaration reference: " + declarationReference);
            System.out.println("Economic operator name: " + operatorName);
            System.out.println("Merchandise records: " + itemCount);
            System.out.printf("Total merchandise value: %.2f DH%n", declarationTotalValue);
            System.out.printf("Total estimated customs  duty: %.2f DH%n", declarationTotalDuty);
            System.out.printf("Total amount including duties: %.2f DH%n", declarationTotalAmount);
            System.out.println("========================================");
        }

        // Calculate and display the global report
        double grandTotalAmount = globalTotalValue + globalTotalDuty;
        System.out.println("\n\n========================================");
        System.out.println("--- GLOBAL CUSTOMS DECLARATION REPORT ---");
        System.out.println("========================================");
        System.out.println("Total declarations processed: " + declarationCount);
        System.out.println("Total merchandise records: " + totalItemCount);
        System.out.printf("Global merchandise value: %.2f DH%n", globalTotalValue);
        System.out.printf("Global estimated customs duties: %.2f DH%n", globalTotalDuty);
        System.out.printf("Grand total including duties: %.2f DH%n", grandTotalAmount);
        System.out.println("========================================");
        scanner.close();
    }
}
