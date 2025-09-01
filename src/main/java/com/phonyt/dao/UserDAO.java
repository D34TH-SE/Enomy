package com.phonyt.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.phonyt.model.User;

public class UserDAO {
	public static boolean insertUser (User user) {
		boolean result= false;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn =
		DriverManager.getConnection("jdbc:mysql://localhost:3306/enomy_finance", "root","Death090600");
			
			String query = "INSERT INTO users (fullname, number, email, password) VALUES (?,?,?,?)";
			PreparedStatement ps= conn.prepareStatement(query);
			ps.setString(1, user.getFullname());
			ps.setString(2, user.getNumber());
			ps.setString(3, user.getEmail());
			ps.setString(4, user.getPassword());
			
			int rowAffected = ps.executeUpdate();
			if (rowAffected > 0) {
				result = true;
			}
			
			conn.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	
	}
