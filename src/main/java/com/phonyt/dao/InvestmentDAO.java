package com.phonyt.dao;

import com.phonyt.model.InvestmentQuote;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import org.springframework.stereotype.Repository;

@Repository
public class InvestmentDAO {

    public boolean save(InvestmentQuote investment) {
        boolean result = false;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/enomy_finance", "root", "Death090600");

            String query = "INSERT INTO investments (lump_sum, monthly_amount, plan_type) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setDouble(1, investment.getLumpSum());
            ps.setDouble(2, investment.getMonthly());
            ps.setString(3, investment.getPlanType());

            int rowAffected = ps.executeUpdate();
            if (rowAffected > 0) {
                result = true;
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
}
