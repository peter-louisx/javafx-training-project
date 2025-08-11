package controller;
import model.Receipt;
import java.io.FileWriter;
import java.io.IOException;

public class ReceiptController {
	
	private String createReceiptContent(Receipt info) {
		String content = "";
		content += "Toko Sepatu BNCC" + "\n";
		content += "====================== \n";
		content += "Kode Sepatu: " + info.getShoeCode()  + "\n";
		content += "Jumlah: " + info.getQuantity() + "\n";
 		content += "Total Pembayaran: " + info.getTotal_payment() + "\n";
		content += "Terima kasih atas pembayaran anda";
		return content;	
	}
	
	public Receipt[] getTransactions() {
		return (new Receipt()).getAllReceipt();
	}
	
	public Receipt checkout(String shoeCode, int quantity, int totalPayment) {
		Receipt receipt = new Receipt("", shoeCode, quantity, totalPayment);
		
	    try (FileWriter writer = new FileWriter("Receipt - " + receipt.getId())) {
            writer.write(createReceiptContent(receipt));
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
	    
	    receipt.insert();
	  
		  
		return receipt;
	}
	
}
