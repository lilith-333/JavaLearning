package com.training.day04;

public class ReturnLoopDemo {
    public static void main(String[] args) {
        System.out.println("Starting search...");

        searchNumber();

        System.out.println("Back inside main.");
    }
    public static void searchNumber() {
        for (int number = 1; number <= 5; number++) {

            if (number == 3) {
                return;
            }

            System.out.println(number);
        }
        System.out.println("Loop completed.");
    }
}
