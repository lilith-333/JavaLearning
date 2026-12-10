package com.training.day04;

import java.sql.SQLException;

public class Application {

    public static void main(String[] args) {

        try {

            int total = DeclarationRepository.countDeclarations();

            System.out.println("Total declarations: " + total);

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
}