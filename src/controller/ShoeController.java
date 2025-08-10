package controller;

import model.Shoe;

public class ShoeController {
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
}
