package view;
import java.util.function.Consumer;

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

public class ShoesListView implements EventHandler<ActionEvent>{
	public BorderPane borderLayout; 
	
	public GridPane gridLayout;
	public Scene scene;
	private TableView<Shoe> table = new TableView<>();
    public ShoeController shoeController = new ShoeController();
    public ReceiptController receiptController = new ReceiptController();
    
    public Button shoeFormNavigate = new Button("Masukkan Sepatu");
    public Button transactionsNavigate = new Button("Lihat semua Transaksi");
    public Button checkoutButton = new Button("Beli Sepatu");
    
    public TextField codeInput = new TextField();
    public TextField modelInput = new TextField();
    public TextField brandInput = new TextField();
    public TextField colorInput = new TextField();
    public TextField priceInput = new TextField();
    
    public TextField quantityInput = new TextField();

	public ShoesListView(Consumer<Shoe> onEdit) {
		borderLayout = new BorderPane();
		scene = new Scene(borderLayout,800,700);
		
		TableColumn<Shoe, String> codeCol = new TableColumn<>("Code");
        codeCol.setCellValueFactory(new PropertyValueFactory<>("code"));
        codeCol.setPrefWidth(100);

        TableColumn<Shoe, String> modelCol = new TableColumn<>("Model");
        modelCol.setCellValueFactory(new PropertyValueFactory<>("model"));
        modelCol.setPrefWidth(100);

        TableColumn<Shoe, String> brandCol = new TableColumn<>("Brand");
        brandCol.setCellValueFactory(new PropertyValueFactory<>("brand"));
        brandCol.setPrefWidth(100);

        TableColumn<Shoe, String> colorCol = new TableColumn<>("Color");
        colorCol.setCellValueFactory(new PropertyValueFactory<>("color"));
        colorCol.setPrefWidth(100);

        TableColumn<Shoe, Integer> priceCol = new TableColumn<>("Price");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceCol.setPrefWidth(100);
        
        TableColumn<Shoe, Void> actionCol = new TableColumn<>("Action");
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button btnEdit = new Button("Edit");
            private final HBox pane = new HBox(5);

            {
                pane.setSpacing(5);
                pane.setAlignment(Pos.CENTER);

                btnEdit.setOnAction(e -> {
                    Shoe shoe = getTableView().getItems().get(getIndex());
                    onEdit.accept(shoe);                    
                });

                pane.getChildren().addAll( btnEdit);
            }
            
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(pane);
                }
            }
        });
        
        
		actionCol.setPrefWidth(258);      
        Shoe shoes[] = shoeController.getShoes();
        table.getColumns().addAll(codeCol, modelCol, brandCol, colorCol, priceCol, actionCol);
        table.setItems(FXCollections.observableArrayList(shoes));        
        table.setRowFactory(tv -> {
            TableRow<Shoe> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getClickCount() == 1) {
                    Shoe clickedShoe = row.getItem();
                    codeInput.setText(clickedShoe.getCode());
                    modelInput.setText(clickedShoe.getModel());
                    brandInput.setText(clickedShoe.getBrand());
                    colorInput.setText(clickedShoe.getColor());
                    priceInput.setText(String.valueOf(clickedShoe.getPrice()));
                }
            });
            return row;
        });
        
        initView();
	}
	
	
	public void initView() {
		VBox mainContainer = new VBox(10);
		HBox navigationsContainer = new HBox(10);
		HBox titleContainer = new HBox();
		
		Text title = new Text("Toko Sepatu BNCC");
		title.setFont(Font.font(null, FontWeight.BOLD, 24));
		titleContainer.getChildren().add(title);
		titleContainer.setAlignment(Pos.CENTER);
		
		
		VBox form = initForm();
		gridLayout = new GridPane();
		
		navigationsContainer.getChildren().addAll(shoeFormNavigate, transactionsNavigate);
		navigationsContainer.setAlignment(Pos.CENTER);
	
		mainContainer.setMinWidth(800);
		mainContainer.setPadding(new Insets(20));
		mainContainer.getChildren().addAll(titleContainer, form, table, navigationsContainer);
		
		gridLayout.add(mainContainer, 0, 0);
		borderLayout.setCenter(gridLayout);
	}
	
	
	public VBox initForm() {
		VBox form = new VBox(10);
		form.setMinWidth(720);
		
		
		checkoutButton.addEventHandler(ActionEvent.ACTION, this);
		
		HBox formButtons = new HBox(10);
		formButtons.getChildren().addAll(checkoutButton);
		formButtons.setAlignment(Pos.BASELINE_RIGHT);
		
		
		//top, right, bottom, left
		form.setMargin(formButtons, new Insets(0,0,10,0));
		
		codeInput.setDisable(true);
		modelInput.setDisable(true);
		brandInput.setDisable(true);
		colorInput.setDisable(true);
		priceInput.setDisable(true);
		
		form.getChildren().addAll(
			new Label("Kode sepatu:"), codeInput,
			new Label("Model sepatu:"), modelInput,
			new Label("Brand sepatu:"), brandInput, 
			new Label("Color sepatu:"), colorInput, 
			new Label("Price sepatu:"), priceInput, 
			new Label("Kuantitas sepatu:"), quantityInput, 
			formButtons
		);
		
		return form;
	}
	
	@Override
	public void handle(ActionEvent event) {
		if(event.getSource() == checkoutButton) {
			String code = codeInput.getText();
			int price =  Integer.parseInt(priceInput.getText());
			int quantity = Integer.parseInt(quantityInput.getText());			
			receiptController.checkout(code, quantity, quantity * price);
		}
	}
}
