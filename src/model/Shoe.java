package model;
import java.sql.*;

public class Shoe extends Database {
	
	private String code;
	private String model;
	private String brand;
	private String color;
	private int price;
	

	public Shoe(String code, String model, String brand, String color, int price) {
		super();
		this.code = code;
		this.model = model;
		this.brand = brand;
		this.color = color;
		this.price = price;
	}
	
	private boolean insert() {
	    try {
	        PreparedStatement query = db.prepareStatement(
	            "INSERT INTO shoes (code, model, brand, color, price) VALUES (?, ?, ?, ?, ?)"
	        );
	        query.setString(1, code);
	        query.setString(2, model);
	        query.setString(3, brand);
	        query.setString(4, color);
	        query.setInt(5, price);
	        query.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	        System.out.println(e.getMessage());
	        return false;
	    }
	}
	
	
	private boolean update(String code, String model, String brand, String color, int price) {
	    try {
	        PreparedStatement query = db.prepareStatement(
	            "UPDATE shoes SET model = ?, brand = ?, color = ?, price = ? WHERE code = ?"
	        );
	        query.setString(1, model);
	        query.setString(2, brand);
	        query.setString(3, color);
	        query.setInt(4, price);
	        query.setString(5, code);
	        query.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	    	System.out.println(e.getMessage());
	        return false;
	    }
	}
	
	private boolean delete(String code) {
	    try {
	        PreparedStatement query = db.prepareStatement(
	            "DELETE FROM shoes WHERE code = ?"
	        );
	        query.setString(1, code);
	        query.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	    	System.out.println(e.getMessage());
	        return false;
	    }
	}


	public String getCode() {
		return code;
	}



	public void setCode(String code) {
		this.code = code;
	}



	public String getModel() {
		return model;
	}



	public void setModel(String model) {
		this.model = model;
	}



	public String getBrand() {
		return brand;
	}



	public void setBrand(String brand) {
		this.brand = brand;
	}



	public String getColor() {
		return color;
	}



	public void setColor(String color) {
		this.color = color;
	}



	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

}
