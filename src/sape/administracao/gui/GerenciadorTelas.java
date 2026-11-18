package sape.administracao.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import java.io.IOException;

public class GerenciadorTelas {

    public static void trocarTela(ActionEvent event, String caminhoFxml, String titulo){
        try {
            FXMLLoader loader = new FXMLLoader(GerenciadorTelas.class.getResource(caminhoFxml));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            // Usa o tamanho preferencial definido no arquivo FXML
            Scene scene = new Scene(root);

            stage.setTitle(titulo);
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            System.err.println("Erro ao carregar a tela: " + caminhoFxml);
            e.printStackTrace();
        }
    }
}