package model;

public class Shoe {
	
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



	public Shoe() {
		// TODO Auto-generated constructor stub
	}
	
	


}
