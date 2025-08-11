package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Receipt extends Database {
	
	private String id;
	private String shoeCode;
	private int quantity;
	private int totalPayment;
	
	public Receipt(String id, String shoeCode, int quantity, int totalPayment) {
		super();
		this.id = createID(id);
		this.shoeCode = shoeCode;
		this.quantity = quantity;
		this.totalPayment = totalPayment;
	}
	
	public Receipt() {};
	
	
	public Receipt[] getAllReceipt() {
		List<Receipt> receipts = new ArrayList<>();

	    try {
	        PreparedStatement query = db.prepareStatement("SELECT * FROM receipts");
	        ResultSet rs = query.executeQuery();

	        while (rs.next()) {
	            receipts.add(new Receipt(
	                rs.getString("id"),
	                rs.getString("shoe_code"),
	                rs.getInt("quantity"),
	                rs.getInt("total_payment")
	            ));
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return receipts.toArray(new Receipt[0]);
	}

	
	public boolean insert() {
	    try {
	        PreparedStatement query = db.prepareStatement(
	            "INSERT INTO receipts (id, shoe_code, quantity, total_payment) VALUES (?, ?, ?, ?)"
	        );
	        query.setString(1, id);
	        query.setString(2, shoeCode);
	        query.setInt(3, quantity);
	        query.setInt(4, totalPayment);

	        query.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	    	System.out.println(e.getMessage());
	        return false;
	    }
	}
	
	public String createID(String id) {
		if(!id.isEmpty()) return id;
		return CodeGenerator.generateReceiptCode();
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
