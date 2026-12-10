package com.training.day04;

import java.util.Scanner;

public class ScannerParameterDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = readName(scanner);
        System.out.println("Welcome " + name);
        scanner.close();
    }
    public static String readName(Scanner scanner) {
        System.out.println("Enter your name: ");
        return scanner.nextLine();
    }
}

