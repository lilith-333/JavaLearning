package com.training.day04;

public class MethodOverloadingDemo {
    public static void main(String[] args) {
        displayMerchandise("Laptop");
        displayMerchandise("Laptop", 5, 5000.0);
        displayMerchandise("Laptop", 5);
    }
    public static void displayMerchandise(String itemName) {
        System.out.println("Name: " + itemName);
    }
    public static void displayMerchandise(String itemName, int quantity) {
        System.out.println("Name: " + itemName + ", Quantity: " + quantity);
    }
    public static void displayMerchandise(String itemName, int quantity, double unitValue) {
        System.out.println("Name: " + itemName + ", Quantity: " + quantity + ", Unit value: " + unitValue);
    }
}
