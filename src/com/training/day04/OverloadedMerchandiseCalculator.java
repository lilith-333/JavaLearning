package com.training.day04;

public class OverloadedMerchandiseCalculator {

    public static void main(String[] args) {
        System.out.printf("%.2f DH%n", calculateItemValue(111));
        System.out.printf("%.2f DH%n", calculateItemValue(3, 111));
        System.out.printf("%.2f DH%n", calculateItemValue(3, 111, 0.10));
    }

    public static double calculateItemValue(double unitValue) {
        return unitValue;
    }

    public static double calculateItemValue(int quantity, double unitValue) {
        return unitValue * quantity;
    }

    public static double calculateItemValue(int quantity, double unitValue, double discountRate) {
        return calculateItemValue(quantity, unitValue) * (1 - discountRate);
    }
}
