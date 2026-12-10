package com.training.day04;

public class VariableScopeDemo {
    public static void main(String[] args) {
        int quantity = 5;
        displayQuantity(quantity);
        if (quantity > 0) {
            double itemValue = 5000;
            System.out.println(itemValue);
        }
    }

    public static void displayQuantity(int quantity) {
        System.out.println(quantity);
    }
}
