package com.phonyt.dao;

import com.phonyt.model.Conversion;
import java.sql.*;

public class CurrencyDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/enomy_finance";
    private String jdbcUsername = "root";
    private String jdbcPassword = "Death090600";

    public boolean save(Conversion conversion) {
        String sql = "INSERT INTO conversions (amount, from_currency, to_currency, converted_amount) VALUES (?, ?, ?, ?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setDouble(1, conversion.getAmount());
            statement.setString(2, conversion.getFromCurrency());
            statement.setString(3, conversion.getToCurrency());
            statement.setDouble(4, conversion.getConvertedAmount());
            int rows = statement.executeUpdate();
            statement.close();
            connection.close();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}