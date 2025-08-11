package model;

import java.security.SecureRandom;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Receipt extends Database {
	
	private String id;
	private String shoeCode;
	private int quantity;
	private int totalPayment;
	private int totalPayed;
	
	public Receipt(String id, String shoeCode, int quantity, int totalPayment, int totalPayed) {
		super();
		this.id = createID(id);
		this.shoeCode = shoeCode;
		this.quantity = quantity;
		this.totalPayment = totalPayment;
		this.totalPayed = totalPayed;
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
	                rs.getInt("total_payment"),
	                rs.getInt("total_payed")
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
	            "INSERT INTO receipts (id, shoe_code, quantity, total_payment, total_payed) VALUES (?, ?, ?, ?, ?)"
	        );
	        query.setString(1, id);
	        query.setString(2, shoeCode);
	        query.setInt(3, quantity);
	        query.setInt(4, totalPayment);
	        query.setInt(5, totalPayed);
	        query.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	    	System.out.println(e.getMessage());
	        return false;
	    }
	}
	
  private String generateReceiptCode() {
    	String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    	SecureRandom random = new SecureRandom();
    	
        StringBuilder sb = new StringBuilder(10);
        
        for (int i = 0; i < 10; i++) {
            sb.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }
        
        return sb.toString();
    }
	
	public String createID(String id) {
		if(!id.isEmpty()) return id;
		return generateReceiptCode();
	}

	
	public String getId() {
		return id;
	}
	
	public String getShoeCode() {
		return shoeCode;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public int getTotal_payment() {
		return totalPayment;
	}
	
	public int getTotal_payed() {
		return totalPayed;
	}
}
