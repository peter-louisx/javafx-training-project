package view;
import controller.*;
import model.Shoe;
import model.Receipt;
import javafx.event.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.*;
import javafx.collections.FXCollections;



public class TransactionsView {
	public BorderPane borderLayout; 
	public GridPane gridLayout;
	public Scene scene;
	private TableView<Receipt> table = new TableView<>();
	public ReceiptController receiptController = new ReceiptController();
	public Button backButton = new Button("Balik ke Halaman Utama");
	
	public TransactionsView() {
		borderLayout = new BorderPane();
		scene = new Scene(borderLayout,800,500);
		
		
		TableColumn<Receipt, String> idCol = new TableColumn<>("ID");
		idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
		idCol.setPrefWidth(118);

        TableColumn<Receipt, String> shoeCodeCol = new TableColumn<>("Kode Sepatu");
        shoeCodeCol.setCellValueFactory(new PropertyValueFactory<>("shoeCode"));
        shoeCodeCol.setPrefWidth(160);

        TableColumn<Receipt, String> quantityCol = new TableColumn<>("Kuantitas");
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        quantityCol.setPrefWidth(160);

        TableColumn<Receipt, String> totalPaymentCol = new TableColumn<>("Total Pembayaran");
        totalPaymentCol.setCellValueFactory(new PropertyValueFactory<>("total_payment"));
        totalPaymentCol.setPrefWidth(160);
        
        TableColumn<Receipt, String> totalPayedCol = new TableColumn<>("Total Dibayarkan");
        totalPayedCol.setCellValueFactory(new PropertyValueFactory<>("total_payed"));
        totalPayedCol.setPrefWidth(160);
        
        Receipt receipts[] = receiptController.getTransactions();
        
        table.getColumns().addAll(idCol, shoeCodeCol, quantityCol, totalPaymentCol, totalPayedCol);
        table.setItems(FXCollections.observableArrayList(receipts));  
        
        initView();
	}
	
	public void initView() {
		VBox mainContainer = new VBox(10);
		gridLayout = new GridPane();
		mainContainer.setMinWidth(800);
		mainContainer.setPadding(new Insets(20));
		mainContainer.getChildren().addAll(backButton, table);
		mainContainer.setAlignment(Pos.CENTER);
		gridLayout.add(mainContainer, 0, 0);
		borderLayout.setCenter(gridLayout);
		
	}

}
