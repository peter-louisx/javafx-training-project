package view;
import controller.ShoeController;
import javafx.event.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;

public class ShoesListView {
	public BorderPane borderLayout; 
	public GridPane gridLayout;
	public Scene scene;
	
    public TextField modelInput = new TextField();
    public TextField brandInput = new TextField();
    public TextField colorInput = new TextField();
    public TextField priceInput = new TextField();
    public Button saveButton = new Button("Save");
    public Button backButton = new Button("Back");
    
    public ShoeController shoeController;


	public ShoesListView() {
		borderLayout = new BorderPane();
		scene = new Scene(borderLayout,800,400);
//		shoeController = new ShoeController();
//		initView();
	}
}
