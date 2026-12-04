package com.training.day04;

public class CustomsMenuMethods {
    public static void main(String[] args) {
        displayHeader();
        displayMenu();
        displayFooter();
        displayPortal();
    }

    public static void displayHeader() {
        System.out.println("================================");
        System.out.println("     CUSTOMS SERVICES PORTAL");
        System.out.println("================================");
    }

    public static void displayMenu() {
        System.out.println("1. Register declaration");
        System.out.println("2. Consult declaration");
        System.out.println("3. Estimate customs duties");
        System.out.println("0. Exit");
    }

    public static void displayFooter() {
        System.out.println("================================");
    }

    public static void displayPortal() {
        displayHeader();
        displayMenu();
        displayFooter();
    }
}
