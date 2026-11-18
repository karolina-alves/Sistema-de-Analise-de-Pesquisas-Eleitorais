package sape;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage palcoPrincipal) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/sape/administracao/gui/Login.fxml"));

        Parent root = loader.load();


        Scene scene = new Scene(root, 400, 450);

        palcoPrincipal.setTitle("SAPE - Sistema de Análise de Pesquisas Eleitorais");
        palcoPrincipal.setScene(scene);
        palcoPrincipal.setResizable(false);
        palcoPrincipal.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}