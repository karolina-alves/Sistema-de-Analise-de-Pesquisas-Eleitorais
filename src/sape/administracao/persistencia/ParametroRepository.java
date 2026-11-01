package sape.administracao.persistencia;

import sape.model.ParametroGlobal;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ParametroRepository {
    private static final String ARQ = "paramentros.dat";

    public void salvarParametros(List<ParametroGlobal> parametros) {
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(ARQ))){
            objectOutputStream.writeObject(parametros);
        } catch (IOException e) {
            System.err.println("Erro ao tentar salvar o arquivo de parâmetros: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public List<ParametroGlobal> carregarParametros() {
        File file = new File(ARQ);

        //Se for a primeira vez rodando retorna uma lista vazia para não quebrar
        if ( !file.exists()){
            return new ArrayList<>();
        }

        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(ARQ))){
            return (List<ParametroGlobal>) objectInputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao tentar carregar o arquivo de parâmetros: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
