package model;

import java.sql.*;

public class Database {
	
	protected Connection db;

	public Database() {
	     try {
	        db = DriverManager.getConnection("jdbc:mysql://localhost:3306/shoestore", "root", "my-secret-pw");
        } catch (SQLException e) {
            e.printStackTrace();
        }
	}
	
	public Connection getConnection() {
		return db;
	}

}
