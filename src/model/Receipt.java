package model;

public class Receipt {
	
	private String id;
	private String shoeCode;
	private int quantity;
	private int total_payment;
	
	public Receipt(String id, String shoeCode, int quantity, int total_payment) {
		super();
		this.id = id;
		this.shoeCode = shoeCode;
		this.quantity = quantity;
		this.total_payment = total_payment;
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
		return total_payment;
	}
	public void setTotal_payment(int total_payment) {
		this.total_payment = total_payment;
	}


}
