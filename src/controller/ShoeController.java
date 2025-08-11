package controller;

import model.Shoe;

public class ShoeController {
	public Shoe[] getShoes() {
		return (new Shoe()).getAllShoes();
	}
	
	public boolean createShoe(String model, String brand, String color, int price) {
		Shoe shoe = new Shoe("", model, brand, color, price);
		return  shoe.insert();
	}
	
	public boolean updateShoe(String code, String model, String brand, String color, int price) {
		Shoe shoe = new Shoe(code);
		return shoe.update(code, model, brand, color, price);
	}
	
	public boolean deleteShoe(String code) {
		Shoe shoe = new Shoe(code);
		return shoe.delete();
	}
	
	public Shoe getShoeByCode(String code) {
		Shoe shoe = new Shoe(code);
		return shoe;
	}
}
