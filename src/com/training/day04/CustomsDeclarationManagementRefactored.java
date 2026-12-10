package com.training.day04;

import java.util.Scanner;

public class CustomsDeclarationManagementRefactored {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        displayHeader();

        int declarationCount = InputValidationDemo.readPositiveInt(scanner, "Enter number of declarations: ", "Error: Number of declarations must be an integer, Try again! ", "Error: Number of declarations must be greater than 0, Try again! ");

        int totalItemCount = 0;
        double globalValue = 0;
        double globalDuty = 0;
        double globalTotal = 0;

        for (int declarationIndex = 1; declarationIndex <= declarationCount; declarationIndex++) {
            String declarationReference = InputValidationDemo.readNonEmptyString(scanner, "Enter declaration reference: ", "Error: Declaration reference mustn't be empty, Try again: ");
            String operatorName = InputValidationDemo.readNonEmptyString(scanner, "Enter operator name: ", "Error: Operator name mustn't be empty, Try again: ");
            int itemCount = InputValidationDemo.readPositiveInt(scanner, "Enter number of items: ", "Error: Number of items must be an integer, Try again! ", "Error: Number of items must be greater than 0, Try again! ");

            double declarationValue = 0;
            double declarationDuty = 0;
            double declarationTotal = 0;

            for (int itemIndex = 1; itemIndex <= itemCount; itemIndex++) {
                String itemName = InputValidationDemo.readNonEmptyString(scanner, "Enter item name: ", "Error: Item name mustn't be empty, Try again: ");
                int quantity = InputValidationDemo.readPositiveInt(scanner, "Enter quantity: ", "Error: Quantity must be an integer, Try again! ", "Error: Quantity must be greater than 0, Try again! ");
                double unitValue = InputValidationDemo.readPositiveDouble(scanner, "Enter unit value: ", "Error: Unit value must be a numeric value, Try again! ", "Error: Unit value must be finite and greater than 0, Try again! ");
                displayCategoryMenu();
                int categoryCode = InputValidationDemo.readIntInRange(scanner, "Enter category code: ", "Error: Category code must be an integer, Try again! ", "Error: Category code must be 1, 2 or 3, Try again!", 1, 3);

                String categoryName = InputValidationDemo.getCategoryName(categoryCode);
                double dutyRate = CustomsDutyCalculator.getDutyRate(categoryCode);
                double itemValue = CustomsDutyCalculator.calculateItemValue(quantity, unitValue);
                double estimatedDuty = CustomsDutyCalculator.calculateDuty(itemValue, dutyRate);
                double totalAmount = CustomsDutyCalculator.calculateTotalAmount(itemValue, estimatedDuty);

                declarationValue += itemValue;
                declarationDuty += estimatedDuty;
                declarationTotal += totalAmount;

                displayMerchandiseSummary(itemName, quantity, unitValue, categoryName, dutyRate, itemValue, estimatedDuty,
                        totalAmount);
            }

            displayDeclarationSummary(declarationIndex, declarationReference, operatorName, itemCount, declarationValue, declarationDuty, declarationTotal);
            totalItemCount += itemCount;
            globalValue += declarationValue;
            globalDuty += declarationDuty;
            globalTotal += declarationTotal;
        }
        displayGlobalSummary(declarationCount, totalItemCount, globalValue, globalDuty, globalTotal);
        scanner.close();
    }

    public static void displayHeader() {
        String headerText = """
                ========================================
                    CUSTOMS DECLARATION MANAGEMENT
                ========================================
                """;
        System.out.println(headerText);
    }

    public static void displayCategoryMenu() {
        String categoryList = """
                --- Merchandise categories ---
                1. Electronics
                2. Textiles
                3. Other merchandise
                """;
        System.out.println(categoryList);
    }

    public static void displayMerchandiseSummary(
            String itemName,
            int quantity,
            double unitValue,
            String categoryName,
            double dutyRate,
            double itemValue,
            double estimatedDuty,
            double totalAmount) {

        System.out.println("\n===== MERCHANDISE SUMMARY =====");
        System.out.println("Merchandise name: " + itemName);
        System.out.println("Quantity: " + quantity);
        System.out.printf("Unit value: %.2f DH%n", unitValue);
        System.out.println("Category: " + categoryName);
        System.out.printf("Duty rate: %.2f%%%n", dutyRate * 100);
        System.out.printf("Item value: %.2f DH%n", itemValue);
        System.out.printf("Estimated duty: %.2f DH%n", estimatedDuty);
        System.out.printf("Total amount: %.2f DH%n", totalAmount);
    }

    public static void displayDeclarationSummary(int declarationIndex,
                                                 String declarationReference,
                                                 String operatorName,
                                                 int itemCount,
                                                 double declarationValue,
                                                 double declarationDuty,
                                                 double declarationTotal) {
        System.out.println("\n\n========================================");
        System.out.printf("          Declaration n°%d %n", declarationIndex);
        System.out.println("========================================");
        System.out.println("Declaration reference: " + declarationReference);
        System.out.println("Economic operator name: " + operatorName);
        System.out.println("Merchandise records: " + itemCount);
        System.out.printf("Total merchandise value: %.2f DH%n", declarationValue);
        System.out.printf("Total estimated customs  duty: %.2f DH%n", declarationDuty);
        System.out.printf("Total amount including duties: %.2f DH%n", declarationTotal);
        System.out.println("========================================");
    }

    public static void displayGlobalSummary(
            int declarationCount,
            int totalItemCount,
            double globalValue,
            double globalDuty,
            double globalTotal) {

        System.out.println("\n\n========================================");
        System.out.println("--- GLOBAL CUSTOMS DECLARATION REPORT ---");
        System.out.println("========================================");
        System.out.println("Total declarations processed: " + declarationCount);
        System.out.println("Total merchandise records: " + totalItemCount);
        System.out.printf("Global merchandise value: %.2f DH%n", globalValue);
        System.out.printf("Global estimated customs duties: %.2f DH%n", globalDuty);
        System.out.printf("Grand total including duties: %.2f DH%n", globalTotal);
        System.out.println("========================================");
    }
}
