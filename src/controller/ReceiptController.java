package controller;
import model.Receipt;

public class ReceiptController {
	public boolean checkout(String shoeCode, int quantity, int totalPayment) {
		Receipt receipt = new Receipt(shoeCode, quantity, totalPayment);
		return receipt.insert();
	}
	
}
