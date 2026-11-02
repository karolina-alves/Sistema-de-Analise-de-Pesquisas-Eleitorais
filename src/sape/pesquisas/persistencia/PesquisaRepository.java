package sape.pesquisas.persistencia;

import sape.pesquisas.model.Pesquisa;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PesquisaRepository {
    private static final String ARQ = "pesquisas.dat";

    public void salvarPesquisas(List<Pesquisa> pesquisas) {
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(ARQ))){
            objectOutputStream.writeObject(pesquisas);
        } catch (IOException e) {
            System.err.println("Erro ao tentar salvar o arquivo de pesquisas: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public List<Pesquisa> carregarPesquisas() {
        File file = new File(ARQ);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(ARQ))){
            return (List<Pesquisa>) objectInputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao tentar carregar o arquivo de pesquisas: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}