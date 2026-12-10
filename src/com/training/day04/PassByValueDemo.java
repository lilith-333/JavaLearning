package com.training.day04;

public class PassByValueDemo {
    public static void main(String[] args) {
        int quantity = 5;
        quantity = increaseQuantity(quantity);
        System.out.println("Outside method: " + quantity);
    }
    public static int increaseQuantity(int quantity) {
//        quantity += 10;
//        System.out.println("Inside method: " + quantity);
        return quantity + 10;
    }
}
