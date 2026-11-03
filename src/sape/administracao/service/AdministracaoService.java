package sape.administracao.service;

import sape.administracao.excecoes.PermissaoNegadaException;
import sape.administracao.excecoes.UsuarioInvalidoException;
import sape.administracao.persistencia.UsuarioRepository;
import sape.model.Perfil;
import sape.model.Usuario;
import sape.model.SessaoAtual;

import java.util.ArrayList;
import java.util.List;

public class AdministracaoService {

    private UsuarioRepository usuarioRepository;
    private List<Usuario> usuariosSistema;

    public AdministracaoService(){
        this.usuarioRepository = new UsuarioRepository();
        this.usuariosSistema = usuarioRepository.carregarUsuarios();
    }

    //Cadastrando novos usuarios
    public void cadastrarUsuario(Usuario usuario) throws UsuarioInvalidoException, PermissaoNegadaException {
        SessaoAtual.getInstance().exigirPermissao(Perfil.ADMINISTRADOR);
        validarDados(usuario);

        //Verificando se o email ja está cadastrado no sistema
        if (buscarEmail(usuario.getEmail()) != null){
            throw new UsuarioInvalidoException("Já existe um usuário com o e-mail " + usuario.getEmail());
        }

        //Salvando o novo usuário no arquivo
        usuariosSistema.add(usuario);
        usuarioRepository.salvarUsuario(usuariosSistema);
    }


    public void excluirUsuario(String email) throws UsuarioInvalidoException, PermissaoNegadaException {
        SessaoAtual.getInstance().exigirPermissao(Perfil.ADMINISTRADOR);
        Usuario usuario = buscarEmail(email);

        if (usuario == null){
            throw new UsuarioInvalidoException("Usuário não encontrado.");
        }

        // O administrador não pode excluior o seu próprio usuário enquanto esta logado
        if (usuario.getEmail().equals(SessaoAtual.getInstance().getUsuarioLogado().getEmail())){
                throw new UsuarioInvalidoException("Você não pode excluir sua própria conta enquanto está logado.");
        }

        usuariosSistema.remove(usuario);
        usuarioRepository.salvarUsuario(usuariosSistema);

    }

    public void alterarStatusUsuario(String email, boolean status) throws UsuarioInvalidoException, PermissaoNegadaException {
        SessaoAtual.getInstance().exigirPermissao(Perfil.ADMINISTRADOR);

        Usuario usuario = buscarEmail(email);
        if (usuario == null){
            throw new UsuarioInvalidoException("Usuário não encontrado.");
        }
    }

    //Listando os usuários salvos
    public List<Usuario> listarUsuarios(){
        return usuariosSistema;
    }

    public void editarUsuario(String email, Usuario novosDados) throws UsuarioInvalidoException, PermissaoNegadaException {
        SessaoAtual.getInstance().exigirPermissao(Perfil.ADMINISTRADOR);

        Usuario usuario = buscarEmail(email);

        if (usuario == null){
            throw new UsuarioInvalidoException("Usuário não encontrado.");
        }

        //Alterando o nome
        if (novosDados.getNome() != null && !novosDados.getNome().trim().isEmpty()){
            usuario.setNome(novosDados.getNome());
        }

        //Alterando email, verificando se está no padrão e se já não existe no sistema
        if (novosDados.getEmail() != null && !novosDados.getEmail().trim().isEmpty() && !novosDados.getEmail().trim().equalsIgnoreCase(email)){
            String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

            //Verificando se o email é válido
            if (!novosDados.getEmail().matches(emailRegex)){
                throw new UsuarioInvalidoException("O formato do e-mail é inválido.");
            }

            //Verificando se o e-mail ja esta sendo usado
            if (buscarEmail(novosDados.getEmail()) != null){
                throw new UsuarioInvalidoException("E-mail já cadastrado.");
            }

            usuario.setEmail(novosDados.getEmail());
        }

        //Alterando a senha
        if (novosDados.getSenha() != null && !novosDados.getSenha().trim().isEmpty()){

            String senhaRegex = "^(?=.*[a-zA-Z])(?=.*[0-9]).{8,}$";
            if (!novosDados.getSenha().matches(senhaRegex)){
                throw new UsuarioInvalidoException("Senha inválida.");
            }

            usuario.setSenha(novosDados.getSenha());
        }

        if ( novosDados.getPerfis() != null && !novosDados.getPerfis().isEmpty()){
            usuario.setPerfis(novosDados.getPerfis());
        }

        usuarioRepository.salvarUsuario(usuariosSistema);
    }

    public List<Usuario> pesquisarUsuarios(String nome, Perfil perfil, Boolean ativo){
        List<Usuario> usuarios = new ArrayList<>();

        for (Usuario usuario : usuariosSistema){
            // se o critério for null ele passar deixando true
            boolean nomeIgual = (nome == null || nome.isEmpty() || usuario.getNome().toLowerCase().contains(nome.toLowerCase()));
            boolean perfilIgual = (perfil == null || usuario.temPerfil(perfil));
            boolean statusIgual = (ativo == null || usuario.isAtivo() == ativo);

            //Adiciona na lista se bater com todos os críterios selecionados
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
        //verificando se o formato de e-mail é válido
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if ( usuario.getEmail() == null || !usuario.getEmail().matches(emailRegex)){
            throw new UsuarioInvalidoException("O formato do e-mail é inválido. Exemplo correto: nome@email.com");
        }
    }

}
