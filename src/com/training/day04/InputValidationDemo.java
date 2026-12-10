package com.training.day04;
import java.util.Scanner;
public class InputValidationDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String itemName = readNonEmptyString(scanner, "Enter merchandise name: ", "Error: Merchandise name mustn't be empty, Try again: ");
        int quantity = readPositiveInt(scanner, "Enter quantity: ", "Error: Quantity must be an integer, Try again! ", "Error: Quantity must be greater than 0, Try again! ");
        double unitValue = readPositiveDouble(scanner, "Enter unit value: ", "Error: Unit value must be a numeric value, Try again! ", "Error: Unit value must be finite and greater than 0, Try again! ");
        String categoryList = """
                            --- Merchandise categories ---
                            1. Electronics
                            2. Textiles
                            3. Other merchandise
                            """;
        System.out.println(categoryList);
        int categoryCode = readIntInRange(scanner, "Enter category code: ", "Error: Category code must be an integer, Try again! ", "Error: Category code must be 1, 2 or 3, Try again!", 1, 3);
        String categoryName = getCategoryName(categoryCode);

        System.out.println("\n===== MERCHANDISE SUMMARY =====");
        System.out.println("Merchandise name: " + itemName);
        System.out.println("Quantity: " + quantity);
        System.out.printf("Unit value: %.2f DH%n", unitValue);
        System.out.println("Category code: " + categoryCode);
        System.out.println("Category name: " + categoryName);

        scanner.close();
    }

    public static String readNonEmptyString(Scanner scanner, String message, String errorMessage) {
        System.out.println(message);
        String input = scanner.nextLine().trim();

        while (input.isEmpty()) {
            System.out.println(errorMessage);
            input= scanner.nextLine().trim();
        }

        return input;
    }

    public static int readPositiveInt(Scanner scanner, String message, String errorMessage1, String errorMessage2) {
        int integer;
        do {
            System.out.println(message);
            while (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println(errorMessage1);
                System.out.println(message);
            }
            integer = scanner.nextInt();
            scanner.nextLine();

            if (integer <= 0) {
                System.out.println(errorMessage2);
            }
        } while (integer <= 0);
        return integer;
    }

    public static double readPositiveDouble(Scanner scanner, String message, String errorMessage1, String errorMessage2) {
        double doubleInput;
        do {
            System.out.println(message);
            while (!scanner.hasNextDouble()) {
                scanner.nextLine();
                System.out.println(errorMessage1);
                System.out.println(message);
            }
            doubleInput = scanner.nextDouble();
            scanner.nextLine();

            if (doubleInput <= 0 || !Double.isFinite(doubleInput)) {
                System.out.println(errorMessage2);
            }
        } while (doubleInput <= 0 || !Double.isFinite(doubleInput));
        return doubleInput;
    }

    public static int readIntInRange(Scanner scanner, String message, String errorMessage1, String errorMessage2, int min, int max) {
        int integerInRange;

        do {
            System.out.println(message);

            while (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println(errorMessage1);
                System.out.println(message);
            }
            integerInRange = scanner.nextInt();
            scanner.nextLine();

            if (integerInRange < min || integerInRange > max) {
                System.out.println(errorMessage2);
            }
        } while (integerInRange < min || integerInRange > max);

        return  integerInRange;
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
}
