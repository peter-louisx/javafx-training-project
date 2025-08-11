package application;
	
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import view.*;


public class Main extends Application {
	private  Stage mainStage;
	private  ShoeFormView shoeForm;
	private  ShoesListView shoesList;
	private static TransactionsView transactionsView;
	
	@Override
	public void start(Stage primaryStage) {
		try {
			mainStage = primaryStage;
			mainStage.setTitle("BNCCShoe");
			navigateShoeList();
			mainStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void navigateShoeList() {
		shoesList = new ShoesListView(shoe -> {
	        navigateUpdateShoeForm(shoe.getCode());
	    });
		mainStage.setScene(shoesList.scene);
		shoesList.shoeFormNavigate.setOnMouseClicked(event -> {
			navigateShoeForm();
		});
		shoesList.transactionsNavigate.setOnMouseClicked(event -> {
			navigateTransactionsView();
		});
	}
	
	public void navigateTransactionsView() {
		transactionsView = new TransactionsView();
		mainStage.setScene(transactionsView.scene);
		transactionsView.backButton.setOnMouseClicked(event -> {
			navigateShoeList();
		});
	}
	
	
	public void navigateShoeForm() {
		shoeForm = new ShoeFormView();
		mainStage.setScene(shoeForm.scene);
		shoeForm.backButton.setOnMouseClicked(event -> {
			navigateShoeList();
		});
	}
	
	public void navigateUpdateShoeForm(String code) {
		shoeForm = new ShoeFormView(code);
		mainStage.setScene(shoeForm.scene);
		shoeForm.backButton.setOnMouseClicked(event -> {
			navigateShoeList();
		});
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
