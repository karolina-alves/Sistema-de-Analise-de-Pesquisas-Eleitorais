package sape.administracao.persistencia;

import sape.model.Usuario;
import sape.model.Perfil;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {

    private static final String ARQ = "Usuario.dat";


    public void salvarUsuario(List<Usuario> usuario) {
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(ARQ))) {
            objectOutputStream.writeObject(usuario);
        } catch (IOException exception) {
            System.err.println("Erro ao tentar salvar no arquivo de usuários: " + exception.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public List<Usuario> carregarUsuarios() {
        File file = new File(ARQ);

        if (!file.exists()) {
            return criarAdministrador();
        }

        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file))) {
            List<Usuario> lista = (List<Usuario>) objectInputStream.readObject();
            if (lista.isEmpty()){
                System.out.println("LIAASTA ESTA VAZIA");
                return criarAdministrador();
            }

            return lista;
        } catch (IOException | ClassNotFoundException exception) {
            return criarAdministrador();
        }
    }


    private List<Usuario> criarAdministrador(){
        List<Usuario> listaInicial = new ArrayList<>();
        System.out.println("CRIE O ADMINISTRADOR");
        Usuario adminPadrao = new Usuario();
        adminPadrao.setNome("Adminstrador");
        adminPadrao.setEmail("admin@sape.com");
        adminPadrao.setSenha("Admin12345");
        adminPadrao.setAtivo(true);

        List<Perfil> perfis = new ArrayList<>();
        perfis.add(Perfil.ADMINISTRADOR);

        adminPadrao.setPerfis(perfis);

        listaInicial.add(adminPadrao);


        this.salvarUsuario(listaInicial);
        return listaInicial;
    }
}