package sape.administracao.service;

import sape.administracao.excecoes.PermissaoNegadaException;
import sape.administracao.persistencia.UsuarioRepository;
import sape.model.Perfil;
import sape.model.Usuario;
import sape.model.SessaoAtual;

import java.util.List;

public class RelatorioAdministrativoService {
    private UsuarioRepository usuarioRepository;

    public RelatorioAdministrativoService(){
        this.usuarioRepository = new UsuarioRepository();
    }

    public String gerarRelatorio() throws PermissaoNegadaException {
        SessaoAtual.getInstance().exigirPermissao(Perfil.ADMINISTRADOR);
        List<Usuario> usuariosCadastrados = usuarioRepository.carregarUsuarios();

        int ativos = 0;
        int inativos = 0;
        int admins = 0;
        int pesquisadores = 0;
        int analistas = 0;

        for (Usuario usuario :usuariosCadastrados){
            if ( usuario.isAtivo()){
                ativos++;
            } else {
                inativos++;
            }

            if ( usuario.temPerfil(Perfil.ADMINISTRADOR)){
                admins++;
            }
            if ( usuario.temPerfil(Perfil.ANALISTA)){
                analistas++;
            }
            if (usuario.temPerfil(Perfil.PESQUISADOR)){
                pesquisadores++;
            }
        }

        String relatorio = "=================================================\n";
        relatorio += "          RELATÓRIO GERAL DE USUÁRIOS          \n";
        relatorio += "=================================================\n\n";

        relatorio += "TOTAL DE USUÁRIOS NO SISTEMA: " + usuariosCadastrados.size() + "\n";
        relatorio += " -> Usuários Ativos: " + ativos + "\n";
        relatorio += " -> Usuários Inativos: " + inativos + "\n\n";

        relatorio += "--- DIVISÃO POR PERFIS DE ACESSO ---\n";
        relatorio += " -> Administradores: " + admins + "\n";
        relatorio += " -> Pesquisadores: " + pesquisadores + "\n";
        relatorio += " -> Analistas Estatísticos: " + analistas + "\n";

        relatorio += "=================================================\n";

        return relatorio;

    }

}
