package sape.administracao.persistencia;

import sape.model.Usuario;
import sape.util.Perfil;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {

    private static final String ARQ = "usuarios.dat";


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
                return criarAdministrador();
            }

            return lista;
        } catch (IOException | ClassNotFoundException exception) {
            return criarAdministrador();
        }
    }


    private List<Usuario> criarAdministrador(){
        List<Usuario> listaInicial = new ArrayList<>();
        List<Perfil> perfis = new ArrayList<>();
        perfis.add(Perfil.ADMINISTRADOR);
        Usuario adminPadrao = new Usuario("Administrador", "admin@sape.com", "Admin12345", perfis);




        adminPadrao.setPerfis(perfis);

        listaInicial.add(adminPadrao);


        this.salvarUsuario(listaInicial);
        return listaInicial;
    }
}