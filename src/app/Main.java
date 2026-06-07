package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/resources/interface.fxml"));
            
            Scene cena = new Scene(root, 750, 450);
            
            primaryStage.setTitle("Evolução TaskManager - MySQL");
            primaryStage.setScene(cena);
            primaryStage.show();
        } catch(Exception e) {
            System.out.println("Erro ao carregar o arquivo FXML. Verifique se o caminho está correto.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}