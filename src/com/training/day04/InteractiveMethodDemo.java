package com.training.day04;

import java.util.Scanner;

public class InteractiveMethodDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter economic operator name: ");
        String operatorName = scanner.nextLine();

        displayOperator(operatorName);

        scanner.close();
    }

    public static void displayOperator(String operatorName) {
        System.out.println("Economic operator: " + operatorName);
    }
}
