package sape.administracao.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.paint.Color;
import sape.administracao.excecoes.PermissaoNegadaException;
import sape.administracao.service.RelatorioAdministrativoService;

public class RelatoriosController {

    @FXML private TextArea areaRelatorio;
    @FXML private Label labelMensagem;

    private RelatorioAdministrativoService relatorioService;

    @FXML
    public void initialize() {
        this.relatorioService = new RelatorioAdministrativoService();
        gerarDados();
    }

    @FXML
    public void gerarDados() {
        try {
            String resultado = relatorioService.gerarRelatorio();
            areaRelatorio.setText(resultado);
            labelMensagem.setTextFill(Color.GREEN);
            labelMensagem.setText("Relatório gerado com sucesso.");
        } catch (PermissaoNegadaException e) {
            areaRelatorio.setText("");
            labelMensagem.setTextFill(Color.RED);
            labelMensagem.setText("Erro de Acesso: " + e.getMessage());
        }
    }

    @FXML
    public void voltarMenu(ActionEvent event) {
        GerenciadorTelas.trocarTela(event, "/sape/administracao/gui/Menu.fxml", "SAPE - Menu");
    }
}