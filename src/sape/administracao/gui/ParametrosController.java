package sape.administracao.gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import sape.administracao.excecoes.ParametroInvalidoException;
import sape.administracao.excecoes.PermissaoNegadaException;
import sape.administracao.service.ParametroService;
import sape.model.ParametroGlobal;
import sape.model.Regiao;
import sape.model.Escolaridade;
import sape.model.FaixaEtaria;
import sape.model.FaixaRenda;
import sape.model.Genero;

import java.lang.reflect.GenericArrayType;
import java.util.List;

public class ParametrosController {

    @FXML private ComboBox<String> comboTipo;
    @FXML private TextField campoValor;
    @FXML private Label labelMensagem;

    @FXML private TableView<ParametroGlobal> tabelaParametros;
    @FXML private TableColumn<ParametroGlobal, String> colTipo;
    @FXML private TableColumn<ParametroGlobal, String> colValor;

    private ParametroService parametroService;
    private ObservableList<ParametroGlobal> parametrosObservable;

    @FXML
    public void initialize() {
        this.parametroService = new ParametroService();

        comboTipo.getItems().addAll("Regiao", "Escolaridade", "Faixa Etaria", "Faixa de Renda", "Genero");

        colTipo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTipoParametro()));
        colValor.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getValor()));

        tabelaParametros.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> preencherFormulario(newValue)
        );

        atualizarTabela();
    }

    private void atualizarTabela() {
        List<ParametroGlobal> lista = parametroService.listarParametros();
        parametrosObservable = FXCollections.observableArrayList(lista);
        tabelaParametros.setItems(parametrosObservable);
        tabelaParametros.refresh();
    }

    private void preencherFormulario(ParametroGlobal p) {
        if (p != null){
            comboTipo.setValue(p.getTipoParametro());
            comboTipo.setDisable(true); // Na edição, não mudamos o tipo, só o valor
            campoValor.setText(p.getValor());
        }
    }

    @FXML
    public void limparFormulario() {
        comboTipo.setValue(null);
        comboTipo.setDisable(false);
        campoValor.clear();
        tabelaParametros.getSelectionModel().clearSelection();
        labelMensagem.setText("");
    }

    @FXML
    public void salvarParametro() {
        String tipo = comboTipo.getValue();
        String valor = campoValor.getText();
        labelMensagem.setText("");

        if (tipo == null){
            limparFormulario();
            mensagemErro("Selecione o tipo de parâmetro.");
            return;
        }

        try {
            ParametroGlobal selecionado = tabelaParametros.getSelectionModel().getSelectedItem();

            if (selecionado != null){
                parametroService.editarParametro(selecionado, valor);
                limparFormulario();
                mensagemSucesso("Parâmetro atualizado com sucesso!");
            } else{
                ParametroGlobal novoParametro = null;

                switch (tipo){
                    case "Regiao":
                        novoParametro = new Regiao(valor);
                        break;
                    case "Escolaridade":
                        novoParametro = new Escolaridade(valor);
                        break;
                    case "Faixa Etaria":
                        novoParametro = new FaixaEtaria(valor);
                        break;
                    case "Faixa de Renda":
                        novoParametro = new FaixaRenda(valor);
                        break;
                    case "Genero":
                        novoParametro = new Genero(valor);
                        break;
                }

                if (novoParametro != null){
                    parametroService.cadastrarParametro(novoParametro);
                    limparFormulario();
                    mensagemSucesso("Parâmetro cadastrado com sucesso!");
                }
            }

            atualizarTabela();
        } catch (ParametroInvalidoException | PermissaoNegadaException e) {
            mensagemErro(e.getMessage());
        }
    }

    @FXML
    public void excluirParametro() {
        ParametroGlobal selecionado = tabelaParametros.getSelectionModel().getSelectedItem();
        if (selecionado != null){
            try {
                parametroService.excluirParametro(selecionado);
                mensagemSucesso("Parâmetro excluído com sucesso!");
                limparFormulario();
                atualizarTabela();
            } catch (ParametroInvalidoException | PermissaoNegadaException e) {
                mensagemErro(e.getMessage());
            }
        } else {
            mensagemErro("Selecione um parâmetro para excluir.");
        }
    }

    @FXML
    public void voltarMenu(ActionEvent event) {
        GerenciadorTelas.trocarTela(event, "/sape/administracao/gui/Menu.fxml", "SAPE - Menu");
    }

    private void mensagemSucesso(String msg) {
        labelMensagem.setTextFill(Color.GREEN);
        labelMensagem.setText(msg);
    }

    private void mensagemErro(String msg) {
        labelMensagem.setTextFill(Color.RED);
        labelMensagem.setText(msg);
    }
}