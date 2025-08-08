package model;

import java.sql.*;

public class Receipt extends Database {
	
	private String id;
	private String shoeCode;
	private int quantity;
	private int totalPayment;
	
	public Receipt(String id, String shoeCode, int quantity, int totalPayment) {
		super();
		this.id = id;
		this.shoeCode = shoeCode;
		this.quantity = quantity;
		this.totalPayment = totalPayment;
	}
	
	private boolean insert() {
	    try {
	        PreparedStatement query = db.prepareStatement(
	            "INSERT INTO receipts (shoeCode, quantity, total_payment) VALUES (?, ?, ?)"
	        );
	        query.setString(1, shoeCode);
	        query.setInt(2, quantity);
	        query.setInt(3, totalPayment);

	        query.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	    	System.out.println(e.getMessage());
	        return false;
	    }
	}

	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getShoeCode() {
		return shoeCode;
	}
	
	public void setShoeCode(String shoeCode) {
		this.shoeCode = shoeCode;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public int getTotal_payment() {
		return totalPayment;
	}
	
	public void setTotal_payment(int total_payment) {
		this.totalPayment = total_payment;
	}

}
