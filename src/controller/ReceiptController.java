package controller;
import model.Receipt;
import java.io.FileWriter;
import java.io.IOException;

public class ReceiptController {
	private String createReceiptContent(Receipt info) {
		String content = "";
		int totalChange = info.getTotal_payed() - info.getTotal_payment();
		
		content += "BNCCShoe \n";
		content += "╭━━╮╭━╮╱╭╮╭━━━┳━━━┳━━━┳╮\n";
		content += "┃╭╮┃┃┃╰╮┃┃┃╭━╮┃╭━╮┃╭━╮┃┃\n";
		content += "┃╰╯╰┫╭╮╰╯┃┃┃╱╰┫┃╱╰┫╰━━┫╰━┳━━┳━━╮\n";
		content += "┃╭━╮┃┃╰╮┃┃┃┃╱╭┫┃╱╭╋━━╮┃╭╮┃╭╮┃┃━┫\n";
		content += "┃╰━╯┃┃╱┃┃┃┃╰━╯┃╰━╯┃╰━╯┃┃┃┃╰╯┃┃━┫\n";
		content += "╰━━━┻╯╱╰━╯╰━━━┻━━━┻━━━┻╯╰┻━━┻━━╯\n";
		content += "====================== \n";
		content += "Kode Transaksi: " + info.getId() + "\n";
		content += "Kode Sepatu: " + info.getShoeCode()  + "\n";
		content += "Jumlah: " + info.getQuantity() + "\n";
 		content += "Total Pembayaran: " + info.getTotal_payment() + "\n";
 		content += "Jumlah Yang Dibayarkan: " + info.getTotal_payed() + "\n";
 		content += "Total Kembalian: " + totalChange + "\n";
 		content += "====================== \n";
 		content += "Terima kasih atas pembayaran anda";
		return content;	
	}
	
	public Receipt[] getTransactions() {
		return (new Receipt()).getAllReceipt();
	}
	
	public Receipt checkout(String shoeCode, int quantity, int totalPayment, int moneyPayed) {
		Receipt receipt = new Receipt("", shoeCode, quantity, totalPayment, moneyPayed);
		
	    try (FileWriter writer = new FileWriter("Receipt - " + receipt.getId())) {
            writer.write(createReceiptContent(receipt));
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
	    
	    receipt.insert();
	 
		return receipt;
	}
	
}
