package sape.administracao.gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import sape.administracao.excecoes.PermissaoNegadaException;
import sape.administracao.excecoes.UsuarioInvalidoException;
import sape.administracao.service.AdministracaoService;
import sape.model.Usuario;
import sape.util.Perfil;

import java.util.ArrayList;
import java.util.List;

public class UsuariosController {

    @FXML private TextField campoNome;
    @FXML private TextField campoEmail;
    @FXML private PasswordField campoSenha;

    @FXML private CheckBox chkAdmin;
    @FXML private CheckBox chkPesq;
    @FXML private CheckBox chkAnalista;
    @FXML private CheckBox chkAtivo;

    @FXML private Label labelMensagem;

    // Componentes da barra de pesquisa
    @FXML private TextField buscaNome;
    @FXML private ComboBox<String> buscaPerfil;
    @FXML private ComboBox<String> buscaStatus;

    @FXML private TableView<Usuario> tabelaUsuarios;
    @FXML private TableColumn<Usuario, String> colNome;
    @FXML private TableColumn<Usuario, String> colEmail;
    @FXML private TableColumn<Usuario, String> colPerfis;
    @FXML private TableColumn<Usuario, String> colStatus;

    private AdministracaoService adminService;
    private ObservableList<Usuario> usuariosObservable;

    private String emailEmEdicao = null;

    @FXML
    public void initialize() {
        this.adminService = new AdministracaoService();

        // Preenche as opções dos filtros de pesquisa
        buscaPerfil.getItems().addAll("ADMINISTRADOR", "PESQUISADOR", "ANALISTA");
        buscaStatus.getItems().addAll("Ativo", "Inativo");

        colNome.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNome()));
        colEmail.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmail()));
        colStatus.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().isAtivo() ? "Ativo" : "Inativo"));

        colPerfis.setCellValueFactory(cellData -> {
            List<Perfil> perfis = cellData.getValue().getPerfis();
            return new SimpleStringProperty(perfis != null ? perfis.toString() : "[]");
        });

        tabelaUsuarios.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> preencherFormulario(newValue)
        );

        atualizarTabela();
    }

    private void atualizarTabela() {
        List<Usuario> lista = adminService.listarUsuarios();
        usuariosObservable = FXCollections.observableArrayList(lista);
        tabelaUsuarios.setItems(usuariosObservable);
        tabelaUsuarios.refresh();
    }

    @FXML
    public void realizarPesquisa() {
        String nome = buscaNome.getText();

        Perfil perfilBusca = null;
        if (buscaPerfil.getValue() != null) {
            perfilBusca = Perfil.valueOf(buscaPerfil.getValue());
        }

        Boolean statusBusca = null;
        if (buscaStatus.getValue() != null) {
            statusBusca = buscaStatus.getValue().equals("Ativo");
        }

        List<Usuario> resultados = adminService.pesquisarUsuarios(nome, perfilBusca, statusBusca);
        usuariosObservable = FXCollections.observableArrayList(resultados);
        tabelaUsuarios.setItems(usuariosObservable);
        tabelaUsuarios.refresh();
    }

    @FXML
    public void limparPesquisa() {
        buscaNome.clear();
        buscaPerfil.setValue(null);
        buscaStatus.setValue(null);
        atualizarTabela();
    }

    private void preencherFormulario(Usuario u) {
        if (u != null) {
            this.emailEmEdicao = u.getEmail();
            campoNome.setText(u.getNome());
            campoEmail.setText(u.getEmail());
            campoSenha.setText("");
            chkAtivo.setSelected(u.isAtivo());

            chkAdmin.setSelected(u.temPerfil(Perfil.ADMINISTRADOR));
            chkPesq.setSelected(u.temPerfil(Perfil.PESQUISADOR));
            chkAnalista.setSelected(u.temPerfil(Perfil.ANALISTA));
        }
    }

    @FXML
    public void limparFormulario() {
        this.emailEmEdicao = null;
        campoNome.clear();
        campoEmail.clear();
        campoSenha.clear();
        chkAtivo.setSelected(true);
        chkAdmin.setSelected(false);
        chkPesq.setSelected(false);
        chkAnalista.setSelected(false);
        tabelaUsuarios.getSelectionModel().clearSelection();
        labelMensagem.setText("");
    }

    @FXML
    public void salvarUsuario() {
        labelMensagem.setText("");

        String nome = campoNome.getText();
        String email = campoEmail.getText();
        String senha = campoSenha.getText();

        List<Perfil> perfisSelecionados = new ArrayList<>();
        if (chkAdmin.isSelected()) perfisSelecionados.add(Perfil.ADMINISTRADOR);
        if (chkPesq.isSelected()) perfisSelecionados.add(Perfil.PESQUISADOR);
        if (chkAnalista.isSelected()) perfisSelecionados.add(Perfil.ANALISTA);

        try {
            if (this.emailEmEdicao != null) {
                Usuario novosDados = new Usuario(nome, email, senha.isEmpty() ? null : senha, perfisSelecionados);
                novosDados.setAtivo(chkAtivo.isSelected());
                adminService.editarUsuario(this.emailEmEdicao, novosDados);
                limparFormulario();
                mensagemSucesso("Usuário atualizado com sucesso!");
            } else {
                Usuario novoUsuario = new Usuario(nome, email, senha, perfisSelecionados);
                novoUsuario.setAtivo(chkAtivo.isSelected());
                adminService.cadastrarUsuario(novoUsuario);
                limparFormulario();
                mensagemSucesso("Usuário cadastrado com sucesso!");
            }

            limparPesquisa();
        } catch (UsuarioInvalidoException | PermissaoNegadaException e) {
            mensagemErro(e.getMessage());
        }
    }

    @FXML
    public void excluirUsuario() {
        Usuario usuarioSelecionado = tabelaUsuarios.getSelectionModel().getSelectedItem();

        if (usuarioSelecionado != null) {
            try {
                adminService.excluirUsuario(usuarioSelecionado.getEmail());
                limparFormulario();
                mensagemSucesso("Usuário excluído com sucesso!");
                limparPesquisa();
            } catch (UsuarioInvalidoException | PermissaoNegadaException e) {
                mensagemErro(e.getMessage());
            }
        } else {
            mensagemErro("Selecione um usuário na tabela para excluir.");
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