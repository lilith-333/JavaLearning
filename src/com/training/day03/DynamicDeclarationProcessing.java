package com.training.day03;

import java.util.Scanner;

public class DynamicDeclarationProcessing {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number of declarations : ");
        int declarationCount = scanner.nextInt();
        
        double grandTotal = 0;
        int totalItemCount = 0;
        
        for (int declarationIndex = 1; declarationIndex <= declarationCount; declarationIndex++) {
            
            double declarationTotal = 0;
            System.out.printf("Enter number of items in declaration %d : ", declarationIndex);
            int itemCount =  scanner.nextInt();
            for (int itemIndex = 1; itemIndex <= itemCount; itemIndex++) {
                System.out.printf("Enter the price of the item n°%d: ", itemIndex);
                double itemPrice = scanner.nextDouble();
                declarationTotal += itemPrice;
            }

            totalItemCount += itemCount;
            grandTotal += declarationTotal;

            System.out.printf("Declaration total is: %.2f DH%n", declarationTotal);

            
        }
        System.out.printf("Grand total is: %.2f DH%n", grandTotal);
        System.out.println("Total item count is: " + totalItemCount);
        scanner.close();
    }
}
