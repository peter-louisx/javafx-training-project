package model;

import java.sql.*;

public class Database {
	
	private Connection connection;

	public Database() {
	     try {
	        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/shoestore", "root", "my-secret-pw");
        } catch (SQLException e) {
            e.printStackTrace();
        }
	}
	
	public Connection getConnection() {
		return connection;
	}

}
