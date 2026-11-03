package sape.model;

import sape.administracao.excecoes.PermissaoNegadaException;
import sape.model.Perfil;
import sape.model.Usuario;

public class SessaoAtual {
    private static SessaoAtual instancia;
    private Usuario usuarioLogado;

    private SessaoAtual(){

    }

    public static SessaoAtual getInstance() {
        if (instancia == null){
           instancia = new SessaoAtual();
        }

        return instancia;
    }

    public void setUsuarioLogado(Usuario usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
    }

    public Usuario getUsuarioLogado(){
        return usuarioLogado;
    }

    public void exigirPermissao(Perfil perfilExigido) throws PermissaoNegadaException {
        if (usuarioLogado == null) {
            throw new PermissaoNegadaException("Acesso Negado: Nenhum usuário logado no sistema.");
        }

        if (!usuarioLogado.temPerfil(perfilExigido)) {
            throw new PermissaoNegadaException("Acesso Negado: Esta funcionalidade exige o perfil de " + perfilExigido);
        }
    }
}

