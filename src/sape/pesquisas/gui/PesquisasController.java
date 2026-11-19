package sape.pesquisas.gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import javafx.util.StringConverter;
import sape.administracao.gui.GerenciadorTelas;
import sape.model.Candidato;
import sape.model.Regiao;
import sape.pesquisas.excecoes.RegraNegocioPesquisaException;
import sape.pesquisas.model.*;
import sape.pesquisas.negocio.PesquisaService;
import sape.util.SessaoAtual;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class PesquisasController {

    @FXML private Label labelPesquisaAtiva;

    @FXML private TextField campoId;
    @FXML private TextField campoNome;
    @FXML private ComboBox<CargoEnum> comboCargo;
    @FXML private ComboBox<TipoPesquisaEnum> comboTipo;
    @FXML private DatePicker dataInicioPicker;
    @FXML private DatePicker dataFimPicker;
    @FXML private TextField campoAmostraPrevista;
    @FXML private TextField campoDescricaoPlano;
    @FXML private TextField campoMetaEstrato;
    @FXML private ComboBox<SituacaoPesquisaEnum> comboSituacao;
    @FXML private Label labelMensagem;

    @FXML private TextField buscaTexto;
    @FXML private ComboBox<CargoEnum> buscaCargo;
    @FXML private ComboBox<TipoPesquisaEnum> buscaTipo;
    @FXML private ComboBox<SituacaoPesquisaEnum> buscaSituacao;

    @FXML private TableView<Pesquisa> tabelaPesquisas;
    @FXML private TableColumn<Pesquisa, String> colId;
    @FXML private TableColumn<Pesquisa, String> colNome;
    @FXML private TableColumn<Pesquisa, String> colCargo;
    @FXML private TableColumn<Pesquisa, String> colTipo;
    @FXML private TableColumn<Pesquisa, String> colSituacao;
    @FXML private TableColumn<Pesquisa, String> colAmostra;

    @FXML private TextField campoEnunciadoPergunta;
    @FXML private ComboBox<String> comboTipoPergunta;
    @FXML private CheckBox chkPerguntaObrigatoria;
    @FXML private ListView<Pergunta> listaPerguntasView;
    @FXML private TextField campoCodigoOpcao;
    @FXML private TextField campoTextoOpcao;
    @FXML private CheckBox chkOpcaoNeutra;
    @FXML private ListView<OpcaoResposta> listaOpcoesView;

    @FXML private ComboBox<Regiao> comboRegioesDisponiveis;
    @FXML private ListView<Regiao> listaRegioesVinculadasView;
    @FXML private ComboBox<Candidato> comboCandidatosDisponiveis;
    @FXML private ListView<Candidato> listaCandidatosVinculadosView;

    @FXML private Label labelResumoAmostra;
    @FXML private ProgressBar barraProgressoAmostra;
    @FXML private Label labelAlertaAmostra;
    @FXML private TextField campoQtdColetada;

    private PesquisaService pesquisaService;
    private Pesquisa pesquisaSelecionada;

    @FXML
    public void initialize() {
        this.pesquisaService = new PesquisaService();

        comboCargo.getItems().setAll(CargoEnum.values());
        comboTipo.getItems().setAll(TipoPesquisaEnum.values());
        comboSituacao.getItems().setAll(SituacaoPesquisaEnum.values());

        buscaCargo.getItems().setAll(CargoEnum.values());
        buscaTipo.getItems().setAll(TipoPesquisaEnum.values());
        buscaSituacao.getItems().setAll(SituacaoPesquisaEnum.values());

        comboTipoPergunta.getItems().addAll("Escolha Única", "Múltipla Escolha");
        comboTipoPergunta.setValue("Escolha Única");

        StringConverter<Candidato> candidatoConverter = new StringConverter<>() {
            @Override
            public String toString(Candidato c) {
                if (c == null) return "";
                String sigla = (c.getPartido() != null) ? c.getPartido().getSigla() : "S/P";
                return c.getNumero() + " - " + c.getNome() + " (" + sigla + " | " + c.getCargo() + ")";
            }
            @Override
            public Candidato fromString(String s) { return null; }
        };
        comboCandidatosDisponiveis.setConverter(candidatoConverter);
        listaCandidatosVinculadosView.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Candidato c, boolean empty) {
                super.updateItem(c, empty);
                setText(empty || c == null ? null : candidatoConverter.toString(c));
            }
        });

        colId.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getId()));
        colNome.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNome()));
        colCargo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCargo().name()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipoPesquisa().name()));
        colSituacao.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getSituacao().name()));
        colAmostra.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getQtdRealizadaEntrevistados() + "/" + c.getValue().getQtdPrevistaEntrevistados()
        ));

        tabelaPesquisas.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) selecionarPesquisa(newVal);
        });

        listaPerguntasView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            atualizarListaOpcoes(newVal);
        });

        carregarDadosIntegrados();
        atualizarTabela(pesquisaService.listarTodas());
    }

    private void carregarDadosIntegrados() {
        comboRegioesDisponiveis.getItems().setAll(pesquisaService.listarRegioesCadastradas());
        comboCandidatosDisponiveis.getItems().setAll(pesquisaService.listarCandidatosCadastrados());
    }

    private void selecionarPesquisa(Pesquisa p) {
        this.pesquisaSelecionada = p;
        labelPesquisaAtiva.setText("Pesquisa Ativa: " + p.getId() + " - " + p.getNome());

        campoId.setText(p.getId());
        campoId.setDisable(true);
        campoNome.setText(p.getNome());
        comboCargo.setValue(p.getCargo());
        comboTipo.setValue(p.getTipoPesquisa());
        comboSituacao.setValue(p.getSituacao());
        campoAmostraPrevista.setText(String.valueOf(p.getQtdPrevistaEntrevistados()));

        try {
            dataInicioPicker.setValue(LocalDate.parse(p.getDataInicio()));
            dataFimPicker.setValue(LocalDate.parse(p.getDataFim()));
        } catch (Exception ignored) {}

        if (p.getPlanoAmostral() != null) {
            campoDescricaoPlano.setText(p.getPlanoAmostral().getDescricao());
            campoMetaEstrato.setText(String.valueOf(p.getPlanoAmostral().getMetaMinimaPorEstrato()));
        } else {
            campoDescricaoPlano.clear();
            campoMetaEstrato.clear();
        }

        atualizarAbasSecundarias();
    }

    private void atualizarAbasSecundarias() {
        if (pesquisaSelecionada == null) {
            listaPerguntasView.getItems().clear();
            listaOpcoesView.getItems().clear();
            listaRegioesVinculadasView.getItems().clear();
            listaCandidatosVinculadosView.getItems().clear();
            return;
        }

        listaPerguntasView.setItems(FXCollections.observableArrayList(pesquisaSelecionada.getListaPerguntas()));
        listaRegioesVinculadasView.setItems(FXCollections.observableArrayList(pesquisaSelecionada.getListaRegioes()));
        listaCandidatosVinculadosView.setItems(FXCollections.observableArrayList(pesquisaSelecionada.getListaCandidatos()));

        int prevista = pesquisaSelecionada.getQtdPrevistaEntrevistados();
        int realizada = pesquisaSelecionada.getQtdRealizadaEntrevistados();
        double percentual = pesquisaSelecionada.calcularPercentual();

        labelResumoAmostra.setText(String.format(
                "Pesquisa: %s | Entrevistas Realizadas: %d de %d (%.1f%% concluído)",
                pesquisaSelecionada.getNome(), realizada, prevista, percentual
        ));
        barraProgressoAmostra.setProgress(Math.min(1.0, percentual / 100.0));

        if (!pesquisaSelecionada.validarMetaAmostral()) {
            labelAlertaAmostra.setTextFill(Color.RED);
            labelAlertaAmostra.setText("ALERTA AMOSTRAL (RF10): Amostra mínima prevista ainda não atingida! Faltam " +
                    (prevista - realizada) + " entrevistas.");
        } else {
            labelAlertaAmostra.setTextFill(Color.GREEN);
            labelAlertaAmostra.setText("META ATINGIDA: A cota mínima prevista de entrevistas foi concluída.");
        }
    }

    private void atualizarListaOpcoes(Pergunta pergunta) {
        if (pergunta == null) {
            listaOpcoesView.getItems().clear();
        } else {
            listaOpcoesView.setItems(FXCollections.observableArrayList(pergunta.getOpcoes()));
        }
    }

    @FXML
    public void salvarPesquisa() {
        try {
            int amostra = Integer.parseInt(campoAmostraPrevista.getText().trim());
            int metaEstrato = campoMetaEstrato.getText().trim().isEmpty() ? 0 : Integer.parseInt(campoMetaEstrato.getText().trim());
            String dtInicio = dataInicioPicker.getValue() != null ? dataInicioPicker.getValue().toString() : "";
            String dtFim = dataFimPicker.getValue() != null ? dataFimPicker.getValue().toString() : "";

            PlanoAmostral plano = new PlanoAmostral(campoDescricaoPlano.getText().trim(), metaEstrato);

            Pesquisa dados = new Pesquisa(
                    campoId.getText().trim(),
                    campoNome.getText().trim(),
                    dtInicio,
                    dtFim,
                    amostra,
                    comboCargo.getValue(),
                    comboTipo.getValue(),
                    SessaoAtual.getInstance().getUsuarioLogado()
            );
            dados.setPlanoAmostral(plano);

            if (pesquisaSelecionada != null) {
                pesquisaService.editarPesquisa(pesquisaSelecionada.getId(), dados);
                exibirSucesso("Pesquisa atualizada com sucesso!");
            } else {
                pesquisaService.cadastrarPesquisa(dados);
                exibirSucesso("Pesquisa cadastrada com sucesso!");
            }

            limparFormulario();
            atualizarTabela(pesquisaService.listarTodas());
        } catch (NumberFormatException e) {
            exibirErro("Informe valores numéricos válidos para amostra e meta por estrato.");
        } catch (RegraNegocioPesquisaException e) {
            exibirErro(e.getMessage());
        }
    }

    @FXML
    public void excluirPesquisa() {
        if (pesquisaSelecionada == null) {
            exibirErro("Selecione uma pesquisa na tabela para excluir.");
            return;
        }
        try {
            pesquisaService.excluirPesquisa(pesquisaSelecionada.getId());
            exibirSucesso("Pesquisa excluída com sucesso!");
            limparFormulario();
            atualizarTabela(pesquisaService.listarTodas());
        } catch (RegraNegocioPesquisaException e) {
            exibirErro(e.getMessage());
        }
    }

    @FXML
    public void alterarSituacao() {
        if (pesquisaSelecionada == null || comboSituacao.getValue() == null) {
            exibirErro("Selecione uma pesquisa e a nova situação.");
            return;
        }
        try {
            pesquisaService.atualizarSituacao(pesquisaSelecionada.getId(), comboSituacao.getValue());
            exibirSucesso("Situação alterada para " + comboSituacao.getValue() + "!");
            atualizarTabela(pesquisaService.listarTodas());
            selecionarPesquisa(pesquisaSelecionada);
        } catch (RegraNegocioPesquisaException e) {
            exibirErro(e.getMessage());
        }
    }

    @FXML
    public void limparFormulario() {
        this.pesquisaSelecionada = null;
        labelPesquisaAtiva.setText("Nenhuma pesquisa selecionada");
        campoId.clear();
        campoId.setDisable(false);
        campoNome.clear();
        comboCargo.setValue(null);
        comboTipo.setValue(null);
        comboSituacao.setValue(null);
        dataInicioPicker.setValue(null);
        dataFimPicker.setValue(null);
        campoAmostraPrevista.clear();
        campoDescricaoPlano.clear();
        campoMetaEstrato.clear();
        tabelaPesquisas.getSelectionModel().clearSelection();
        atualizarAbasSecundarias();
    }

    @FXML
    public void filtrarPesquisas() {
        List<Pesquisa> filtradas = pesquisaService.filtrarPesquisas(
                buscaTexto.getText(),
                buscaCargo.getValue(),
                buscaTipo.getValue(),
                buscaSituacao.getValue()
        );
        atualizarTabela(filtradas);
    }

    @FXML
    public void limparFiltros() {
        buscaTexto.clear();
        buscaCargo.setValue(null);
        buscaTipo.setValue(null);
        buscaSituacao.setValue(null);
        atualizarTabela(pesquisaService.listarTodas());
    }

    @FXML
    public void adicionarPergunta() {
        if (pesquisaSelecionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecione uma pesquisa na Aba 1 primeiro.");
            return;
        }
        try {
            String enunciado = campoEnunciadoPergunta.getText();
            int ordem = pesquisaSelecionada.getListaPerguntas().size() + 1;
            String idPerg = UUID.randomUUID().toString().substring(0, 6);

            Pergunta pergunta = "Múltipla Escolha".equals(comboTipoPergunta.getValue())
                    ? new PerguntaMultiplaEscolha(idPerg, enunciado, ordem)
                    : new PerguntaEscolhaUnica(idPerg, enunciado, ordem);

            pergunta.setObrigatoria(chkPerguntaObrigatoria.isSelected());

            pesquisaService.adicionarPergunta(pesquisaSelecionada.getId(), pergunta);
            campoEnunciadoPergunta.clear();
            chkPerguntaObrigatoria.setSelected(true);
            atualizarAbasSecundarias();
        } catch (RegraNegocioPesquisaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    public void removerPergunta() {
        Pergunta sel = listaPerguntasView.getSelectionModel().getSelectedItem();
        if (pesquisaSelecionada == null || sel == null) return;
        try {
            pesquisaService.removerPergunta(pesquisaSelecionada.getId(), sel);
            atualizarAbasSecundarias();
            listaOpcoesView.getItems().clear();
        } catch (RegraNegocioPesquisaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    public void adicionarOpcao() {
        Pergunta pergSel = listaPerguntasView.getSelectionModel().getSelectedItem();
        if (pesquisaSelecionada == null || pergSel == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecione uma pergunta na lista à esquerda.");
            return;
        }
        try {
            int cod = Integer.parseInt(campoCodigoOpcao.getText().trim());
            OpcaoResposta opcao = new OpcaoResposta(cod, campoTextoOpcao.getText().trim(), chkOpcaoNeutra.isSelected());
            pesquisaService.adicionarOpcaoAPergunta(pesquisaSelecionada.getId(), pergSel, opcao);
            campoCodigoOpcao.clear();
            campoTextoOpcao.clear();
            chkOpcaoNeutra.setSelected(false);
            atualizarListaOpcoes(pergSel);
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "O código da opção deve ser um número inteiro.");
        } catch (RegraNegocioPesquisaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    public void removerOpcao() {
        Pergunta pergSel = listaPerguntasView.getSelectionModel().getSelectedItem();
        OpcaoResposta opSel = listaOpcoesView.getSelectionModel().getSelectedItem();
        if (pesquisaSelecionada == null || pergSel == null || opSel == null) return;
        try {
            pesquisaService.removerOpcaoDePergunta(pesquisaSelecionada.getId(), pergSel, opSel);
            atualizarListaOpcoes(pergSel);
        } catch (RegraNegocioPesquisaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    public void vincularRegiao() {
        if (pesquisaSelecionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecione uma pesquisa na Aba 1 primeiro.");
            return;
        }
        try {
            pesquisaService.associarRegiao(pesquisaSelecionada.getId(), comboRegioesDisponiveis.getValue());
            atualizarAbasSecundarias();
        } catch (RegraNegocioPesquisaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    public void removerRegiao() {
        Regiao sel = listaRegioesVinculadasView.getSelectionModel().getSelectedItem();
        if (pesquisaSelecionada == null || sel == null) return;
        try {
            pesquisaService.removerRegiao(pesquisaSelecionada.getId(), sel);
            atualizarAbasSecundarias();
        } catch (RegraNegocioPesquisaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    public void vincularCandidato() {
        if (pesquisaSelecionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecione uma pesquisa na Aba 1 primeiro.");
            return;
        }
        try {
            pesquisaService.associarCandidato(pesquisaSelecionada.getId(), comboCandidatosDisponiveis.getValue());
            atualizarAbasSecundarias();
        } catch (RegraNegocioPesquisaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    public void removerCandidato() {
        Candidato sel = listaCandidatosVinculadosView.getSelectionModel().getSelectedItem();
        if (pesquisaSelecionada == null || sel == null) return;
        try {
            pesquisaService.removerCandidato(pesquisaSelecionada.getId(), sel);
            atualizarAbasSecundarias();
        } catch (RegraNegocioPesquisaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    public void registrarColeta() {
        if (pesquisaSelecionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecione uma pesquisa na Aba 1 primeiro.");
            return;
        }
        try {
            int qtd = Integer.parseInt(campoQtdColetada.getText().trim());
            pesquisaService.registrarEntrevistasRealizadas(pesquisaSelecionada.getId(), qtd);
            campoQtdColetada.clear();
            atualizarAbasSecundarias();
            atualizarTabela(pesquisaService.listarTodas());
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Informe um número inteiro de entrevistas.");
        } catch (RegraNegocioPesquisaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    public void voltarMenu(ActionEvent event) {
        GerenciadorTelas.trocarTela(event, "/sape/administracao/gui/Menu.fxml", "SAPE - Menu");
    }

    private void atualizarTabela(List<Pesquisa> lista) {
        tabelaPesquisas.setItems(FXCollections.observableArrayList(lista));
        tabelaPesquisas.refresh();
    }

    private void exibirSucesso(String msg) {
        labelMensagem.setTextFill(Color.GREEN);
        labelMensagem.setText(msg);
    }

    private void exibirErro(String msg) {
        labelMensagem.setTextFill(Color.RED);
        labelMensagem.setText(msg);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String msg) {
        Alert alert = new Alert(tipo);
        alert.setTitle("Módulo de Pesquisas");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}