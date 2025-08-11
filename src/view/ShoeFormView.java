package view;
import controller.ShoeController;
import model.Shoe;
import javafx.event.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;

public class ShoeFormView implements EventHandler<ActionEvent>{
	public BorderPane borderLayout;
	
	public GridPane gridLayout;
	
	public Scene scene;
	
	public String formType;
	public String shoeCode;
	
    public TextField modelInput = new TextField();
    public TextField brandInput = new TextField();
    public TextField colorInput = new TextField();
    public TextField priceInput = new TextField();
    
    
    public Button saveButton = new Button("Simpan");
    public Button deleteButton = new Button("Hapus");
    public Button backButton = new Button("Balik ke Halaman Utama");
    
    public boolean successSubmit = false;
    public String successMessage = "";
    
    public boolean shoeDeleted = false;
    
    public ShoeController shoeController = new ShoeController();


	public ShoeFormView() {
		borderLayout = new BorderPane();
		scene = new Scene(borderLayout,800,400);
		this.formType = "add";
		initView();
	}
	
	public ShoeFormView(String code) {
		borderLayout = new BorderPane();
		scene = new Scene(borderLayout,800,400);
		this.formType = "update";
		Shoe shoe = shoeController.getShoeByCode(code);
		this.shoeCode = shoe.getCode();
		modelInput.setText(shoe.getModel());
		brandInput.setText(shoe.getBrand());
		colorInput.setText(shoe.getColor());
		priceInput.setText(String.valueOf(shoe.getPrice()));
		initView();
	}
	
	public void initView() {
		VBox form = initForm();
		gridLayout = new GridPane();
		
		if(successSubmit) {
			gridLayout.add(initSuccessMessage(), 0, 0);
		} else {
			gridLayout.add(form, 0, 0);
		}
		
		borderLayout.setCenter(gridLayout);
	}
	
	public VBox initSuccessMessage() {
		VBox successContainer = new VBox(10);
		Text successMessage = new Text(this.successMessage);
		
		successContainer.setMinWidth(800);
		successContainer.setMinHeight(400);
		successMessage.setFont(Font.font(null, FontWeight.BOLD, 24));
		successContainer.setAlignment(Pos.CENTER);
		successContainer.getChildren().addAll(successMessage, backButton);
		
		return successContainer;
	}
	
	public VBox initForm() {
		VBox form = new VBox(10);
		form.setMinWidth(800);
		form.setPadding(new Insets(20));
		
		HBox titleContainer = new HBox();
		titleContainer.setMargin(titleContainer, new Insets(0, 0, 10, 0));
		
		Text title = new Text("Form Sepatu");	
		title.setFont(Font.font(null, FontWeight.BOLD, 24));
		
		
//		form.setBackground(new Background(new BackgroundFill(
//		        Color.LIGHTBLUE, CornerRadii.EMPTY, Insets.EMPTY
//		)));
		
		saveButton.addEventHandler(ActionEvent.ACTION, this);
		
		HBox formButtons = new HBox(10);
		formButtons.getChildren().add(saveButton);
		
		if(formType.equals("update")) {
			formButtons.getChildren().add(deleteButton);
			deleteButton.addEventHandler(ActionEvent.ACTION, this);
		}
		
		
		formButtons.getChildren().add(backButton);
		
		formButtons.setAlignment(Pos.CENTER);
		
		titleContainer.getChildren().addAll(title);
		titleContainer.setAlignment(Pos.CENTER);
	
		form.getChildren().addAll(
			titleContainer,
			new Label("Model sepatu:"), modelInput,
			new Label("Brand sepatu:"), brandInput, 
			new Label("Warna sepatu:"), colorInput, 
			new Label("Harga sepatu:"), priceInput, 
			formButtons
		);
		
		
		if(successSubmit) {
			form.getChildren().addAll(new Label("Submit Success"));
		}
		
		return form;
	}
	
	
	@Override
	public void handle(ActionEvent event) {
		if(event.getSource() == saveButton) {
			String model = modelInput.getText();
			String brand = brandInput.getText();
			String color = colorInput.getText();
			int price =  Integer.parseInt(priceInput.getText());
			
			if(formType.equals("add")) {
				shoeController.createShoe(model, brand, color, price);
				modelInput.clear(); brandInput.clear(); colorInput.clear(); priceInput.clear();
				successMessage = "Sepatu Berhasil Ditambahkan";
			} else {
				shoeController.updateShoe(this.shoeCode, model, brand, color, price);
				successMessage = "Detail Sepatu Berhasil Diubah";
			}
			
			successSubmit = true;
			initView();
		} else if(event.getSource() == deleteButton) {
			shoeController.deleteShoe(this.shoeCode);
			successSubmit = true;
			shoeDeleted = true;
			successMessage = "Sepatu " + this.shoeCode + " Berhasil Dihapus";
			initView();
		}
		
	}

}
