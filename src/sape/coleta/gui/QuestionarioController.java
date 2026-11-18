package sape.coleta.gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import sape.coleta.service.ColetaServico;
import sape.model.Entrevista;
import sape.model.Resposta;
import sape.model.StatusEntrevista;
import sape.pesquisas.model.OpcaoResposta;
import sape.pesquisas.model.Pergunta;

import java.util.List;
import java.util.UUID;

public class QuestionarioController {

    @FXML private Label lblTituloEntrevista;
    @FXML private Label lblStatusEntrevista;

    @FXML private ComboBox<Pergunta> comboPergunta;
    @FXML private ComboBox<OpcaoResposta> comboOpcao;
    @FXML private TextField campoTextoLivre;
    @FXML private ComboBox<String> comboTipoResposta;

    @FXML private Button btnSalvarResposta;
    @FXML private Button btnFinalizar;

    @FXML private TableView<Resposta> tabelaRespostas;
    @FXML private TableColumn<Resposta, String> colPergunta;
    @FXML private TableColumn<Resposta, String> colResposta;
    @FXML private TableColumn<Resposta, String> colTipo;

    private ColetaServico coletaServico;
    private Entrevista entrevista;

    @FXML
    public void initialize() {
        comboTipoResposta.setItems(FXCollections.observableArrayList("VALIDA", "BRANCO", "NULA"));
        comboTipoResposta.setValue("VALIDA");

        comboPergunta.setConverter(new StringConverter<Pergunta>() {
            @Override
            public String toString(Pergunta p) {
                if (p == null) return "";
                String obrigatoria = p.isObrigatoria() ? "[OBRIGATÓRIA] " : "[Opcional] ";
                return obrigatoria + p.getOrdem() + ". " + p.getEnunciado();
            }
            @Override
            public Pergunta fromString(String s) { return null; }
        });

        comboOpcao.setConverter(new StringConverter<OpcaoResposta>() {
            @Override
            public String toString(OpcaoResposta o) {
                return o == null ? "" : o.getCodigo() + " - " + o.getTexto();
            }
            @Override
            public OpcaoResposta fromString(String s) { return null; }
        });

        // Quando escolhe uma pergunta, carrega as opções dela no comboOpcao
        comboPergunta.valueProperty().addListener((obs, antiga, novaPergunta) -> {
            comboOpcao.getItems().clear();
            campoTextoLivre.clear();
            if (novaPergunta != null && novaPergunta.getOpcoes() != null && !novaPergunta.getOpcoes().isEmpty()) {
                comboOpcao.setItems(FXCollections.observableArrayList(novaPergunta.getOpcoes()));
                comboOpcao.setDisable(false);
            } else {
                comboOpcao.setDisable(true);
            }
        });

        colPergunta.setCellValueFactory(cell -> {
            Pergunta p = cell.getValue().getPergunta();
            return new SimpleStringProperty(p != null ? p.getEnunciado() : "-");
        });
        colResposta.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getOpcaoEscolhida()));
        colTipo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getTipoResposta()));
    }

    public void inicializarDados(ColetaServico servico, Entrevista entrevista) {
        this.coletaServico = servico;
        this.entrevista = entrevista;

        if (entrevista.getPesquisa() != null && entrevista.getPesquisa().getListaPerguntas() != null) {
            comboPergunta.setItems(FXCollections.observableArrayList(entrevista.getPesquisa().getListaPerguntas()));
        }

        atualizarTela();
    }

    private void atualizarTela() {
        String nomePesquisa = entrevista.getPesquisa() != null ? entrevista.getPesquisa().getNome() : "-";
        lblTituloEntrevista.setText("Entrevista: " + entrevista.getId() + " | Pesquisa: " + nomePesquisa);
        lblStatusEntrevista.setText("Status atual: " + entrevista.getStatus());

        List<Resposta> respostas = entrevista.getRespostas();
        if (respostas != null) {
            tabelaRespostas.setItems(FXCollections.observableArrayList(respostas));
            tabelaRespostas.refresh();
        }

        boolean concluida = (entrevista.getStatus() == StatusEntrevista.CONCLUIDA);
        btnSalvarResposta.setDisable(concluida);
        btnFinalizar.setDisable(concluida);
    }

    @FXML
    public void salvarResposta() {
        try {
            Pergunta pergunta = comboPergunta.getValue();
            if (pergunta == null) {
                throw new IllegalArgumentException("Selecione uma pergunta antes de registrar a resposta.");
            }

            String textoEscolhido;
            if (comboOpcao.getValue() != null) {
                textoEscolhido = comboOpcao.getValue().getTexto();
            } else if (campoTextoLivre.getText() != null && !campoTextoLivre.getText().trim().isEmpty()) {
                textoEscolhido = campoTextoLivre.getText().trim();
            } else {
                throw new IllegalArgumentException("Selecione uma opção de resposta ou preencha o campo de texto.");
            }

            String idResposta = "RESP-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
            Resposta novaResposta = new Resposta(idResposta, pergunta, textoEscolhido, comboTipoResposta.getValue());

            this.entrevista = coletaServico.adicionarResposta(this.entrevista, novaResposta);

            comboOpcao.setValue(null);
            campoTextoLivre.clear();
            atualizarTela();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Sucesso", "Resposta registrada!");

        } catch (RuntimeException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Erro ao Registrar Resposta", e.getMessage());
        }
    }

    @FXML
    public void finalizarEntrevista() {
        try {
            this.entrevista = coletaServico.finalizarEntrevista(this.entrevista);
            atualizarTela();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Entrevista Concluída",
                    "Todas as perguntas obrigatórias foram validadas e a entrevista foi finalizada!");
        } catch (RuntimeException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Não foi possível finalizar", e.getMessage());
        }
    }

    @FXML
    public void fecharJanela() {
        Stage stage = (Stage) lblTituloEntrevista.getScene().getWindow();
        stage.close();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String msg) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}