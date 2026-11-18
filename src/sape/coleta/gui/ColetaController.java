package sape.coleta.gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import sape.administracao.gui.GerenciadorTelas;
import sape.administracao.service.ParametroService;
import sape.coleta.service.ColetaServico;
import sape.model.*;
import sape.pesquisas.model.Pesquisa;
import sape.pesquisas.negocio.PesquisaService;
import sape.util.SessaoAtual;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

public class ColetaController {

    @FXML private TextField campoIdEntrevista;
    @FXML private ComboBox<Pesquisa> comboPesquisa;
    @FXML private ComboBox<Regiao> comboRegiao;
    @FXML private ComboBox<Genero> comboGenero;
    @FXML private ComboBox<FaixaEtaria> comboFaixaEtaria;
    @FXML private ComboBox<Escolaridade> comboEscolaridade;
    @FXML private ComboBox<FaixaRenda> comboFaixaRenda;

    @FXML private TableView<Entrevista> tabelaEntrevistas;
    @FXML private TableColumn<Entrevista, String> colId;
    @FXML private TableColumn<Entrevista, String> colPesquisa;
    @FXML private TableColumn<Entrevista, String> colPerfil;
    @FXML private TableColumn<Entrevista, String> colStatus;

    private ColetaServico coletaServico;
    private PesquisaService pesquisaService;
    private ParametroService parametroService;

    @FXML
    public void initialize() {
        this.coletaServico = new ColetaServico();
        this.pesquisaService = new PesquisaService();
        this.parametroService = new ParametroService();

        configurarCombos();
        configurarTabela();
        carregarDadosIniciais();
    }

    private void configurarCombos() {
        comboPesquisa.setConverter(new StringConverter<Pesquisa>() {
            @Override
            public String toString(Pesquisa p) {
                return p == null ? "" : p.getId() + " - " + p.getNome();
            }
            @Override
            public Pesquisa fromString(String s) { return null; }
        });

        configurarComboParametro(comboRegiao);
        configurarComboParametro(comboGenero);
        configurarComboParametro(comboFaixaEtaria);
        configurarComboParametro(comboEscolaridade);
        configurarComboParametro(comboFaixaRenda);
    }

    private <T extends ParametroGlobal> void configurarComboParametro(ComboBox<T> combo) {
        combo.setConverter(new StringConverter<T>() {
            @Override
            public String toString(T param) {
                return param == null ? "" : param.getValor();
            }
            @Override
            public T fromString(String s) { return null; }
        });
    }

    private void configurarTabela() {
        colId.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getId()));
        colPesquisa.setCellValueFactory(cell -> {
            Pesquisa p = cell.getValue().getPesquisa();
            return new SimpleStringProperty(p != null ? p.getNome() : "-");
        });
        colPerfil.setCellValueFactory(cell -> {
            Participante part = cell.getValue().getParticipante();
            if (part == null) return new SimpleStringProperty("-");
            String reg = part.getRegiao() != null ? part.getRegiao().getValor() : "?";
            String gen = part.getGenero() != null ? part.getGenero().getValor() : "?";
            return new SimpleStringProperty(reg + " / " + gen);
        });
        colStatus.setCellValueFactory(cell -> {
            StatusEntrevista st = cell.getValue().getStatus();
            return new SimpleStringProperty(st != null ? st.name() : "-");
        });
    }

    private void carregarDadosIniciais() {
        List<Pesquisa> pesquisas = pesquisaService.listarTodas();
        if (pesquisas != null) {
            comboPesquisa.setItems(FXCollections.observableArrayList(pesquisas));
        }

        List<ParametroGlobal> parametros = parametroService.listarParametros();
        if (parametros != null) {
            for (ParametroGlobal p : parametros) {
                if (p instanceof Regiao) comboRegiao.getItems().add((Regiao) p);
                else if (p instanceof Genero) comboGenero.getItems().add((Genero) p);
                else if (p instanceof FaixaEtaria) comboFaixaEtaria.getItems().add((FaixaEtaria) p);
                else if (p instanceof Escolaridade) comboEscolaridade.getItems().add((Escolaridade) p);
                else if (p instanceof FaixaRenda) comboFaixaRenda.getItems().add((FaixaRenda) p);
            }
        }

        atualizarTabela();
    }

    private void atualizarTabela() {
        tabelaEntrevistas.setItems(FXCollections.observableArrayList(coletaServico.listarTodas()));
        tabelaEntrevistas.refresh();
    }

    @FXML
    public void registrarEntrevista() {
        try {
            String idEntrevista = campoIdEntrevista.getText() != null ? campoIdEntrevista.getText().trim() : "";
            if (idEntrevista.isEmpty()) {
                throw new IllegalArgumentException("Informe um identificador para a entrevista.");
            }

            String idParticipante = "PART-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
            Participante participante = new Participante(
                    idParticipante,
                    comboGenero.getValue(),
                    comboFaixaEtaria.getValue(),
                    comboEscolaridade.getValue(),
                    comboFaixaRenda.getValue(),
                    comboRegiao.getValue()
            );

            Usuario logado = SessaoAtual.getInstance().getUsuarioLogado();
            String nomeEntrevistador = (logado != null) ? logado.getNome() : "Entrevistador Padrão";
            Entrevistador entrevistador = new Entrevistador("ENT-USER", nomeEntrevistador);

            Entrevista nova = new Entrevista(
                    idEntrevista,
                    comboPesquisa.getValue(),
                    participante,
                    entrevistador
            );

            coletaServico.registrarNovaEntrevista(nova);

            atualizarTabela();
            limparFormulario();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Sucesso", "Entrevista registrada com sucesso!");

        } catch (RuntimeException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Erro de Validação", e.getMessage());
        }
    }

    @FXML
    public void abrirQuestionario() {
        Entrevista selecionada = tabelaEntrevistas.getSelectionModel().getSelectedItem();
        if (selecionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atenção", "Selecione uma entrevista na tabela para responder.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/sape/coleta/gui/Questionario.fxml"));
            Parent root = loader.load();

            QuestionarioController controller = loader.getController();
            controller.inicializarDados(coletaServico, selecionada);

            Stage modal = new Stage();
            modal.setTitle("Questionário - Entrevista " + selecionada.getId());
            modal.setScene(new Scene(root));
            modal.initModality(Modality.APPLICATION_MODAL);
            modal.centerOnScreen();
            modal.showAndWait();

            // Atualiza a tabela ao fechar para refletir novas respostas ou status CONCLUIDA
            atualizarTabela();

        } catch (IOException e) {
            e.printStackTrace();
            mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível abrir a tela do questionário.");
        }
    }

    @FXML
    public void limparFormulario() {
        campoIdEntrevista.clear();
        comboPesquisa.setValue(null);
        comboRegiao.setValue(null);
        comboGenero.setValue(null);
        comboFaixaEtaria.setValue(null);
        comboEscolaridade.setValue(null);
        comboFaixaRenda.setValue(null);
    }

    @FXML
    public void voltarMenu(ActionEvent event) {
        GerenciadorTelas.trocarTela(event, "/sape/administracao/gui/Menu.fxml", "Menu Principal - SAPE");
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String msg) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}