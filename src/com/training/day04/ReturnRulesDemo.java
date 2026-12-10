package com.training.day04;

public class ReturnRulesDemo {
    public static void main(String[] args) {
        System.out.println(getDutyRate(1));
        System.out.println(getDutyRate(2));
    }

    public static double getDutyRate(int categoryCode) {

        if(categoryCode == 1) {
            return 0.10;
        }
        return 0.0;
    }

}
