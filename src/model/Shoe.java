package model;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Shoe extends Database {
	
	private String code;
	private String model;
	private String brand;
	private String color;
	private int price;
	

	public Shoe(String code, String model, String brand, String color, int price) {
		super();
		this.model = model;
		this.brand = brand;
		this.code = createCode(code);
		this.color = color;
		this.price = price;
	}
	
	public Shoe(String code) {
		this.code = code;
		getShoeByCode(code);
	}
	
	public Shoe() {};
	
	private String createCode(String code) {
		if(!code.isBlank()) return code;
		
		String firstChar = model.substring(0, 1).toUpperCase();
	    int nextNumber = 1;

	    try {
	        PreparedStatement query = db.prepareStatement(
	            "SELECT code FROM shoes ORDER BY code DESC LIMIT 1"
	        );
	        
	        ResultSet rs = query.executeQuery();

	        if (rs.next()) {
	            String lastCode = rs.getString("code");
	            int lastNumber = Integer.parseInt(lastCode.substring(1));
	            nextNumber = lastNumber + 1;
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    
	    return String.format("%s%03d", firstChar, nextNumber);
	}
	
	private void getShoeByCode(String code) {
	    try {
	        PreparedStatement query = db.prepareStatement(
	            "SELECT * FROM shoes WHERE code = ?"
	        );
	        query.setString(1, code);
	        ResultSet rs = query.executeQuery();

	        if (rs.next()) {
	        	this.model = rs.getString("model");
	        	this.brand = rs.getString("brand");
	        	this.color = rs.getString("color");
	        	this.price = rs.getInt("price");
	        	return;
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	
	public Shoe[] getAllShoes() {
		List<Shoe> shoes = new ArrayList<>();

	    try {
	        PreparedStatement query = db.prepareStatement("SELECT * FROM shoes");
	        ResultSet rs = query.executeQuery();

	        while (rs.next()) {
	            shoes.add(new Shoe(
	                rs.getString("code"),
	                rs.getString("model"),
	                rs.getString("brand"),
	                rs.getString("color"),
	                rs.getInt("price")
	            ));
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return shoes.toArray(new Shoe[0]);
	}


	
	public boolean insert() {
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
	
	
	public boolean update(String code, String model, String brand, String color, int price) {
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
	        this.model = model;
	        this.brand = brand;
	        this.color = color;
	        this.price = price;
	        return true;
	    } catch (SQLException e) {
	    	System.out.println(e.getMessage());
	        return false;
	    }
	}
	
	public boolean delete() {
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
