package com.training.day04;

public class MethodIntroduction {
    public static void main(String[] args) {
        System.out.println("--- Loop demonstration ---");
        for (int i = 1; i <= 3; i++) {
            displayWelcome();
        }
    }

    public static void displayWelcome() {
        System.out.println("Welcome to the customs application.");
    }
}
