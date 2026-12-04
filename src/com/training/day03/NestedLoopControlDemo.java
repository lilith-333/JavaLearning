package com.training.day03;

public class NestedLoopControlDemo {
    static void main(String[] args) {

        for (int declarationIndex = 1; declarationIndex <= 3; declarationIndex++) {

            System.out.println("Declaration " + declarationIndex);

            for (int itemIndex = 1; itemIndex <= 4; itemIndex++) {

                System.out.println("    Item (before break) " + itemIndex);

                if (itemIndex == 3) {
                    break;
                }

                System.out.println("    Item (after break) " + itemIndex);
            }
        }

        System.out.println("\n--- Continue example ---");

        for (int declarationIndex = 1; declarationIndex <= 3; declarationIndex++) {

            System.out.println("Declaration " + declarationIndex);

            for (int itemIndex = 1; itemIndex <= 4; itemIndex++) {

                System.out.println("    Item (before continue) " + itemIndex);

                if (itemIndex == 3) {
                    System.out.println("    Item (before inner continue) " + itemIndex);
                    continue;
                }

                System.out.println("    Item (after continue) " + itemIndex);
            }
        }
    }
}
