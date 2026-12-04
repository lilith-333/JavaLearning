package com.training.day03;

import java.util.Scanner;

public class DeclarationValueCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double grandTotal = 0;

        for (int declarationIndex = 1; declarationIndex <= 3; declarationIndex++) {
            System.out.printf("---Declaration %d ---%n", declarationIndex);

            double declarationTotal = 0;

            for (int itemIndex = 1; itemIndex <= 3; itemIndex++) {
                System.out.print("Enter value of item " + itemIndex + ": ");
                double itemValue = scanner.nextDouble();
                declarationTotal += itemValue;

            }

            grandTotal += declarationTotal;

            System.out.printf(
                    "Declaration total: %.2f DH%n", declarationTotal
            );

        }

        System.out.printf(
                "Grand total: %.2f DH%n", grandTotal
        );

        scanner.close();
    }
}
