package com.training.day04;
import java.util.Scanner;
public class CustomsDutyCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== CUSTOMS DUTY CALCULATOR =====");
        System.out.println("Enter merchandise name: ");
        String itemName = scanner.nextLine().trim();

        while (itemName.isEmpty()) {
            System.out.println("Error: Merchandise name mustn't be empty");
            System.out.println("Enter merchandise name: ");
            itemName = scanner.nextLine().trim();
        }

        System.out.println("Enter quantity: ");
        int quantity = scanner.nextInt();
        boolean validQuantity = isValidQuantity(quantity);
        if (validQuantity) {
            System.out.println("quantity valid");
        } else {
            System.out.println("quantity invalid");
        }

        System.out.println("Enter unit value: ");
        double unitValue = scanner.nextDouble();
        boolean validUnitValue = isValidUnitValue(unitValue);
        if (validUnitValue) {
            System.out.println("Unit value valid");
        } else {
            System.out.println("Unit value invalid");
        }

        System.out.println("--- Merchandise categories ---");
        System.out.println("1. Electronics");
        System.out.println("2. Textiles");
        System.out.println("3. Other merchandise");
        System.out.println("Enter category Code: ");
        int categoryCode = scanner.nextInt();
        boolean validCategoryCode = isValidCategoryCode(categoryCode);
        if (!validCategoryCode) {
            System.out.println("Category Code invalid");
        }

        if (validQuantity && validUnitValue && validCategoryCode) {
            String categoryName = getCategoryName(categoryCode);
            double itemValue = calculateItemValue(quantity,unitValue);
            double dutyRate = getDutyRate(categoryCode);
            double estimatedDuty = calculateDuty(itemValue, dutyRate);
            double totalAmount = calculateTotalAmount(itemValue, estimatedDuty);

            System.out.println("\n===== MERCHANDISE SUMMARY =====");
            System.out.println("Merchandise name: " + itemName);
            System.out.println("Quantity: " + quantity);
            System.out.printf("Unit value: %.2f DH%n", unitValue);
            System.out.println("Category: " + categoryName);
            System.out.printf("Duty rate: %.2f%%%n", dutyRate * 100);
            System.out.printf("Item value: %.2f DH%n", itemValue);
            System.out.printf("Estimated duty: %.2f DH%n", estimatedDuty);
            System.out.printf("Total amount: %.2f DH%n", totalAmount);
        } else {
            System.out.println("Calculation cancelled: Invalid merchandise information.");
        }

        scanner.close();
    }

    public static boolean isValidQuantity(int quantity) {
        return quantity > 0;
    }

    public static boolean isValidUnitValue(double unitValue) {
        return unitValue > 0 && Double.isFinite(unitValue);
    }

    public static boolean isValidCategoryCode(int categoryCode) {
        return categoryCode > 0 && categoryCode < 4;
    }

    public static String getCategoryName(int categoryCode) {
        switch (categoryCode) {
            case 1 -> {
                return "Electronics";
            }
            case 2 -> {
                return "Textiles";
            }
            case 3 -> {
                return "Other merchandise";
            }
            default -> {
                return "Unknown category";
            }
        }
    }

    public static double getDutyRate(int categoryCode) {
        switch (categoryCode) {
            case 1 -> {
                return 0.10;
            }
            case 2 -> {
                return 0.20;
            }
            case 3 -> {
                return 0.05;
            }
            default -> {
                return 0.0;
            }
        }
    }

    public static double calculateItemValue(int quantity, double unitValue) {
        return unitValue * quantity;
    }

    public static double calculateDuty(double itemValue, double dutyRate) {
        return itemValue * dutyRate;
    }

    public static double calculateTotalAmount(double itemValue, double estimatedDuty) {
        return itemValue + estimatedDuty;
    }

}