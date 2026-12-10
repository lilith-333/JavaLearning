package com.training.day04;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DatabaseConnection {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/customs_training";
        String username = "postgres";
        String password = "lilly333@adii";

        try (Connection connection =
                     DriverManager.getConnection(url, username, password)) {

            System.out.println("Database connected successfully!");

            String sql = "SELECT * FROM declarations";

            try (PreparedStatement statement =
                         connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    System.out.println("Declaration ID: "
                            + result.getInt("declaration_id"));

                    System.out.println("Operator: "
                            + result.getString("operator_name"));

                    System.out.println("Merchandise: "
                            + result.getString("merchandise_name"));

                    System.out.println("Declared value: "
                            + result.getBigDecimal("declared_value") + " DH");

                    System.out.println("Status: "
                            + result.getString("status"));

                    System.out.println("--------------------------");
                }
            }

        } catch (SQLException e) {

            System.out.println("Connection failed!");
            System.out.println(e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {

        String url = "jdbc:postgresql://localhost:5432/customs_training";
        String username = "postgres";
        String password = "lilly333@adii";

        return DriverManager.getConnection(url, username, password);
    }
}