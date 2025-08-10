package application;
	
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import view.*;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			BorderPane root = new BorderPane();
			ShoeFormView shoeForm = new ShoeFormView();
			ShoesListView shoesList = new ShoesListView();
			TransactionsView transactionsView = new TransactionsView();
			primaryStage.setScene(shoeForm.scene);
			primaryStage.show();
			
			
			shoeForm.backButton.setOnMouseClicked(event -> {
				primaryStage.setScene(shoesList.scene);
			});
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
