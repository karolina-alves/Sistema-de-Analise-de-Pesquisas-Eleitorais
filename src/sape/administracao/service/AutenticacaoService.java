package sape.administracao.service;

import sape.administracao.excecoes.UsuarioInvalidoException;
import sape.administracao.persistencia.UsuarioRepository;
import sape.model.Usuario;
import sape.util.SessaoAtual;
import java.util.List;

public class AutenticacaoService {

    private UsuarioRepository usuarioRepository;

    public AutenticacaoService(){
        this.usuarioRepository = new UsuarioRepository();
    }

    public void Login(String email, String senha) throws UsuarioInvalidoException {
        List<Usuario> usuariosCadastrados = usuarioRepository.carregarUsuarios();

        for ( Usuario usuario : usuariosCadastrados){
            if ( usuario.getEmail() != null && usuario.getEmail().equals(email) && usuario.getSenha() != null && usuario.getSenha().equals(senha) ){
                if (!usuario.isAtivo()){
                    throw new UsuarioInvalidoException("Acesso negado: Este usuário está desativado.");
                }
                SessaoAtual.getInstance().setUsuarioLogado(usuario);
                return;
            }
        }

        throw new UsuarioInvalidoException("E-mail ou senha incorretos.");
    }

    public void Logout(){
        SessaoAtual.getInstance().setUsuarioLogado(null);
    }
}
