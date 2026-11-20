package sape.administracao.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import sape.administracao.service.AutenticacaoService;
import sape.model.Usuario;
import sape.util.Perfil;
import sape.util.SessaoAtual;

public class MenuController {

    @FXML private Label labelBemVindo;
    @FXML private Label labelPerfis;

    @FXML private Button btnUsuarios;
    @FXML private Button btnParametros;
    @FXML private Button btnRelatorios;

    @FXML private Button btnPesquisas;
    @FXML private Button btnColeta;
    @FXML private Button btnEstatistica;

    private AutenticacaoService authService;

    @FXML
    public void initialize() {
        this.authService = new AutenticacaoService();
        Usuario usuarioLogado = SessaoAtual.getInstance().getUsuarioLogado();

        if (usuarioLogado != null) {
            labelBemVindo.setText("Bem-vindo(a), " + usuarioLogado.getNome());
            labelPerfis.setText("Perfis de acesso: " + usuarioLogado.getPerfis());

            boolean isAdmin = usuarioLogado.temPerfil(Perfil.ADMINISTRADOR);
            boolean isPesquisador = usuarioLogado.temPerfil(Perfil.PESQUISADOR);
            boolean isAnalista = usuarioLogado.temPerfil(Perfil.ANALISTA);

            // Módulo 1: Apenas Administradores
            configurarVisibilidadeBotao(btnUsuarios, isAdmin);
            configurarVisibilidadeBotao(btnParametros, isAdmin);
            configurarVisibilidadeBotao(btnRelatorios, isAdmin);

            // Módulos 2 e 3: Pesquisador ou Administrador
            configurarVisibilidadeBotao(btnPesquisas, isPesquisador || isAdmin);
            configurarVisibilidadeBotao(btnColeta, isPesquisador || isAdmin);

            // Módulo 4: Analista ou Administrador
            configurarVisibilidadeBotao(btnEstatistica, isAnalista || isAdmin);
        }
    }

    private void configurarVisibilidadeBotao(Button botao, boolean permitido) {
        botao.setVisible(permitido);
        botao.setManaged(permitido); // Evita deixar espaços em branco na tela
    }

    @FXML
    public void abrirAdministrarUsuarios(ActionEvent event) {
        GerenciadorTelas.trocarTela(event, "/sape/administracao/gui/Usuarios.fxml", "Gerenciar Usuários");
    }

    @FXML
    public void abrirConfigurarParametros(ActionEvent event) {
        GerenciadorTelas.trocarTela(event, "/sape/administracao/gui/Parametros.fxml", "Gerenciar Parâmetros");
    }

    @FXML
    public void abrirRelatorios(ActionEvent event) {
        GerenciadorTelas.trocarTela(event, "/sape/administracao/gui/Relatorios.fxml", "Relatórios do Sistema");
    }

    @FXML
    public void abrirModuloPesquisas(ActionEvent event) {
        GerenciadorTelas.trocarTela(event,"/sape/pesquisas/gui/Pesquisas.fxml", "Pesquisas");
    }

    @FXML
    public void abrirModuloColeta(ActionEvent event) {
        GerenciadorTelas.trocarTela(event, "/sape/coleta/gui/Coleta.fxml", "Coleta e Amostra");
    }

    @FXML
    public void abrirModuloEstatistica(ActionEvent event) {
        mostrarAvisoIntegracao("Módulo de Análise Estatística e Relatórios");
    }

    private void mostrarAvisoIntegracao(String nomeModulo) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Integração de Módulos");
        alert.setHeaderText(nomeModulo);
        alert.setContentText("Acesso autorizado para o seu perfil! Conecte aqui a tela desenvolvida pelo integrante responsável por este módulo.");
        alert.showAndWait();
    }

    @FXML
    public void fazerLogout(ActionEvent event) {
        authService.Logout();
        GerenciadorTelas.trocarTela(event, "/sape/administracao/gui/Login.fxml", "SAPE - Login");
    }
}