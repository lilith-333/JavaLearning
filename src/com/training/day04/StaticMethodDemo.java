package com.training.day04;

public class StaticMethodDemo {

    public static void main(String[] args) {
        displayWelcome();

        StaticMethodDemo demo = new StaticMethodDemo();
        demo.displayMessage();
    }
    public static void displayWelcome() {
        System.out.println("Welcome to the customs portal");
    }
    public void displayMessage() {
        System.out.println("Merchandise management system");
    }
}
