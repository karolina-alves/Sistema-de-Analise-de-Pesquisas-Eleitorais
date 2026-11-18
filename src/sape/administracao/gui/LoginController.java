package sape.administracao.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import sape.administracao.excecoes.UsuarioInvalidoException;
import sape.administracao.service.AutenticacaoService;
import sape.administracao.gui.GerenciadorTelas;


public class LoginController {

    // As anotações @FXML conectam as variáveis com os campos desenhados na tela
    @FXML
    private TextField campoEmail;

    @FXML
    private PasswordField campoSenha;

    @FXML
    private Label labelMensagem;

    @FXML
    private Button botaoEntrar;

    private AutenticacaoService authService;

    @FXML
    public void initialize() {
        this.authService = new AutenticacaoService();
    }

    @FXML
    public void fazerLogin(ActionEvent event) {
        String email = campoEmail.getText();
        String senha = campoSenha.getText();


        labelMensagem.setText("");

        try {
            authService.Login(email, senha);
            labelMensagem.setTextFill(Color.GREEN);
            labelMensagem.setText("Login realizado com sucesso! Carregando menu...");
            GerenciadorTelas.trocarTela(event, "/sape/administracao/gui/Menu.fxml", "SAPE - Menu");
        } catch (UsuarioInvalidoException e) {
            labelMensagem.setTextFill(Color.RED);
            labelMensagem.setText(e.getMessage());
        }
    }
}