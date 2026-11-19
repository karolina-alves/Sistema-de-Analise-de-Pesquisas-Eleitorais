package sape.administracao.service;

import sape.administracao.excecoes.PermissaoNegadaException;
import sape.administracao.excecoes.UsuarioInvalidoException;
import sape.administracao.persistencia.UsuarioRepository;
import sape.util.Perfil;
import sape.model.Usuario;
import sape.util.SessaoAtual;

import java.util.ArrayList;
import java.util.List;

public class AdministracaoService {

    private UsuarioRepository usuarioRepository;
    private List<Usuario> usuariosSistema;

    public AdministracaoService(){
        this.usuarioRepository = new UsuarioRepository();
        this.usuariosSistema = usuarioRepository.carregarUsuarios();
    }


    public void cadastrarUsuario(Usuario usuario) throws UsuarioInvalidoException, PermissaoNegadaException {
        SessaoAtual.getInstance().exigirPermissao(Perfil.ADMINISTRADOR);
        validarDados(usuario);

        if (buscarEmail(usuario.getEmail()) != null){
            throw new UsuarioInvalidoException("Já existe um usuário com o e-mail " + usuario.getEmail());
        }

        usuariosSistema.add(usuario);
        usuarioRepository.salvarUsuario(usuariosSistema);
    }


    public void excluirUsuario(String email) throws UsuarioInvalidoException, PermissaoNegadaException {
        SessaoAtual.getInstance().exigirPermissao(Perfil.ADMINISTRADOR);
        Usuario usuario = buscarEmail(email);

        if (usuario == null){
            throw new UsuarioInvalidoException("Usuário não encontrado.");
        }

        if (usuario.getEmail().equals(SessaoAtual.getInstance().getUsuarioLogado().getEmail())){
            throw new UsuarioInvalidoException("Você não pode excluir sua própria conta enquanto está logado.");
        }

        usuariosSistema.remove(usuario);
        usuarioRepository.salvarUsuario(usuariosSistema);

    }


    public List<Usuario> listarUsuarios(){
        return usuariosSistema;
    }

    public void editarUsuario(String email, Usuario novosDados) throws UsuarioInvalidoException, PermissaoNegadaException {
        SessaoAtual.getInstance().exigirPermissao(Perfil.ADMINISTRADOR);

        Usuario usuario = buscarEmail(email);

        if (usuario == null){
            throw new UsuarioInvalidoException("Usuário não encontrado.");
        }

        if (!novosDados.isAtivo() && usuario.getEmail().equalsIgnoreCase(SessaoAtual.getInstance().getUsuarioLogado().getEmail())){
            throw new UsuarioInvalidoException("Você não pode desativar sua própria conta enquanto está logado.");
        }

        validarNome(novosDados.getNome());
        usuario.setNome(novosDados.getNome());


        if (novosDados.getEmail() == null || novosDados.getEmail().trim().isEmpty()){
            throw new UsuarioInvalidoException("O e-mail não pode ficar vazio.");
        }

        if (!novosDados.getEmail().trim().isEmpty() && !novosDados.getEmail().trim().equalsIgnoreCase(email)){
            validarEmail(novosDados.getEmail());


            if (buscarEmail(novosDados.getEmail()) != null){
                throw new UsuarioInvalidoException("E-mail já cadastrado.");
            }

            usuario.setEmail(novosDados.getEmail());
        }

        if (novosDados.getSenha() != null && !novosDados.getSenha().trim().isEmpty()){
            validarSenha(novosDados.getSenha());

            usuario.setSenha(novosDados.getSenha());
        }

        if ( novosDados.getPerfis() != null && !novosDados.getPerfis().isEmpty()){
            usuario.setPerfis(novosDados.getPerfis());
        } else{
            throw new UsuarioInvalidoException("O usuário deve possuir pelo menos um perfil de acesso.");
        }


        usuario.setAtivo(novosDados.isAtivo());

        usuarioRepository.salvarUsuario(usuariosSistema);
    }

    public List<Usuario> pesquisarUsuarios(String nome, Perfil perfil, Boolean ativo){
        List<Usuario> usuarios = new ArrayList<>();

        for (Usuario usuario : usuariosSistema){
            boolean nomeIgual = (nome == null || nome.isEmpty() || usuario.getNome().toLowerCase().contains(nome.toLowerCase()));
            boolean perfilIgual = (perfil == null || usuario.temPerfil(perfil));
            boolean statusIgual = (ativo == null || usuario.isAtivo() == ativo);

            if (nomeIgual && perfilIgual && statusIgual){
                usuarios.add(usuario);
            }
        }

        return usuarios;
    }

    /*METODOS AUXILIARES*/

    private Usuario buscarEmail(String email){
        for ( Usuario usuario : usuariosSistema){
            if ( usuario.getEmail().equalsIgnoreCase(email)){
                return usuario;
            }
        }

        return null;
    }

    private void validarDados(Usuario usuario) throws UsuarioInvalidoException {
        if (usuario == null){
            throw new UsuarioInvalidoException("Dados do usuário inválidos.");
        }

        validarNome(usuario.getNome());
        validarEmail(usuario.getEmail());
        validarSenha(usuario.getSenha());

        if (usuario.getPerfis() == null || usuario.getPerfis().isEmpty()){
            throw new UsuarioInvalidoException("Selecione pelo menos um perfil de acesso para o usuário.");
        }
    }

    private void validarEmail(String email) throws UsuarioInvalidoException {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (email == null || !email.trim().matches(emailRegex)){
            throw new UsuarioInvalidoException("O formato do e-mail é inválido. Exemplo correto: nome@email.com");
        }
    }

    private void validarSenha(String senha) throws UsuarioInvalidoException {
        String senhaRegex = "^(?=.*[a-zA-Z])(?=.*[0-9]).{8,}$";

        if (senha == null || !senha.matches(senhaRegex)){
            throw new UsuarioInvalidoException("A senha deve ter no mínimo 8 caracteres, contendo letras e números.");
        }
    }

    private void validarNome(String nome) throws UsuarioInvalidoException {
        if (nome == null || nome.trim().isEmpty()){
            throw new UsuarioInvalidoException("O nome do usuário não pode estar vazio.");
        }

        String nomeRegex = "^[A-Za-z ]+$";
        if (!nome.trim().matches(nomeRegex)){
            throw new UsuarioInvalidoException("O nome deve conter apenas letras.");
        }
    }

}
