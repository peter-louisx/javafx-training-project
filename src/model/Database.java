package model;

import java.sql.*;


// QUERY BUAT SCHEMA
//
//CREATE SCHEMA shoestore
//
//CREATE TABLE shoes (
//	    code      VARCHAR(10) PRIMARY KEY,
//	    model          VARCHAR(100) NOT NULL,
//	    brand          VARCHAR(100) NOT NULL,
//	    color          VARCHAR(100) NOT NULL,
//	    price          VARCHAR(100) NOT NULL
//	);
//
//CREATE TABLE receipts (
//    id     VARCHAR(10) PRIMARY KEY,
//    shoe_code      VARCHAR(10) NOT NULL,
//    quantity       INTEGER NOT NULL,
//    total_payment INTEGER NOT NULL,
//    total_payed INTEGER NOT NULL,
//    FOREIGN KEY (shoe_code) REFERENCES shoes(code)
//);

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
