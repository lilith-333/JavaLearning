package com.training.day04;

public class StaticMethodReuseDemo {
    public static void main(String[] args) {
        double itemValue = CustomsDutyCalculator.calculateItemValue(2, 5000);
        System.out.println(itemValue);
    }
}
