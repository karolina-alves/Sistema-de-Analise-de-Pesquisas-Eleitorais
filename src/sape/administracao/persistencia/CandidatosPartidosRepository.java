package sape.administracao.persistencia;

import sape.model.Candidato;
import sape.util.Cargo;
import sape.model.Partido;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CandidatosPartidosRepository {
    private static final String ARQ_PARTIDOS = "partidos.dat";
    private static final String ARQ_CANDIDATOS = "candidatos.dat";

    public void salvarPartidos(List<Partido> partidos) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ARQ_PARTIDOS))) {
            out.writeObject(partidos);
        } catch (IOException e) {
            System.err.println("Erro ao salvar partidos: " + e.getMessage());
        }
    }

    public void salvarCandidatos(List<Candidato> candidatos) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ARQ_CANDIDATOS))) {
            out.writeObject(candidatos);
        } catch (IOException e) {
            System.err.println("Erro ao salvar candidatos: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public List<Candidato> carregarCandidatos() {
        File file = new File(ARQ_CANDIDATOS);
        if (!file.exists()) {
            return inicializarDadosFicticios();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            List<Candidato> lista = (List<Candidato>) in.readObject();
            if (lista.isEmpty()) return inicializarDadosFicticios();
            return lista;
        } catch (IOException | ClassNotFoundException e) {
            return inicializarDadosFicticios();
        }
    }

    private List<Candidato> inicializarDadosFicticios() {
        System.out.println("CRIANDO DADOS INICIAIS DE CANDIDATOS E PARTIDOS...");
        List<Partido> partidos = new ArrayList<>();
        List<Candidato> candidatos = new ArrayList<>();

        Partido p1 = new Partido("Partido da Tecnologia", "PTec", 99);
        Partido p2 = new Partido("Partido da Educação", "PEdu", 88);
        partidos.add(p1);
        partidos.add(p2);

        Candidato c1 = new Candidato("Ana Silva", 99000, Cargo.DEPUTADO_DISTRITAL, p1);
        Candidato c2 = new Candidato("Bruno Costa", 8812, Cargo.DEPUTADO_FEDERAL, p2);
        Candidato c3 = new Candidato("Carlos Mendes", 991, Cargo.SENADOR, p1);
        Candidato c4 = new Candidato("Daniela Santos", 88, Cargo.GOVERNADOR, p2);
        Candidato c5 = new Candidato("Eduardo Lima", 99, Cargo.PRESIDENTE, p1);

        p1.adicionarCandidato(c1);
        p1.adicionarCandidato(c3);
        p1.adicionarCandidato(c5);

        p2.adicionarCandidato(c2);
        p2.adicionarCandidato(c4);

        candidatos.add(c1);
        candidatos.add(c2);
        candidatos.add(c3);
        candidatos.add(c4);
        candidatos.add(c5);

        salvarPartidos(partidos);
        salvarCandidatos(candidatos);

        return candidatos;
    }
}