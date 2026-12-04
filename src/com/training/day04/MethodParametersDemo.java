package com.training.day04;

public class MethodParametersDemo {
    public static void main(String[] args) {
        displayOperator("Atlas Trading");
        displayOperator("Horizon Import");
        displayOperator("Morocco Logistics");

        String companyName = "Casablanca Import";
        displayOperator(companyName);
    }

    public static void displayOperator(String operatorName) {
        System.out.println("Economic operator: " + operatorName);
    }
}
