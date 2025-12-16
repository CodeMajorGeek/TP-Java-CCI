package fr.cci.tpjava.front;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

	/**
	 * Entry point for the JavaFX client application.
	 */
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/cci/tpjava/front/main-view.fxml"));
		Parent root = loader.load();

		Scene scene = new Scene(root, 380, 520);
		primaryStage.setTitle("Le Petit Grain");
		primaryStage.setResizable(false);
		primaryStage.setScene(scene);
		primaryStage.show();
	}

}
