package com.training.day04;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DeclarationRepository {

        public static int countDeclarations() throws SQLException {

            String sql = "SELECT COUNT(*) FROM declarations";

            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getInt(1);
                }

                return 0;
            }
        }

}