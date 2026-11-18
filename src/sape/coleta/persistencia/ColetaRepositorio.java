package sape.coleta.persistencia;

import sape.model.Entrevista;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ColetaRepositorio {
    private static final String ARQUIVO = "entrevistas.dat";

    public void salvar(List<Entrevista> entrevistas) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            out.writeObject(entrevistas);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar o arquivo de entrevistas: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public List<Entrevista> carregar() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) {
            return new ArrayList<>(); // Retorna lista vazia na primeira execução
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (List<Entrevista>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Erro ao carregar o arquivo de entrevistas: " + e.getMessage());
        }
    }
}