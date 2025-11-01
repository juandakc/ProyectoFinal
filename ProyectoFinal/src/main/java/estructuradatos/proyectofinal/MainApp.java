package estructuradatos.proyectofinal;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class MainApp extends Application {
	@Override
	public void start(Stage primaryStage) {
		BorderPane root = new BorderPane();
		root.setCenter(new Label("SyncUp - Motor de Recomendaciones"));
		Scene scene = new Scene(root, 800, 600);
		primaryStage.setTitle("SyncUp");
		primaryStage.setScene(scene);
		primaryStage.show();
	}

	public static void main(String[] args) { launch(args); }
}
