package sape.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Partido implements Serializable {
    private String nome;
    private String sigla;
    private int numero;
    private List<Candidato> candidatos;

    public Partido(String nome, String sigla, int numero) {
        this.nome = nome;
        this.sigla = sigla;
        this.numero = numero;
        this.candidatos = new ArrayList<>();
    }

    public void adicionarCandidato(Candidato candidato) {
        this.candidatos.add(candidato);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSigla() { return sigla; }
    public void setSigla(String sigla) { this.sigla = sigla; }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public List<Candidato> getCandidatos() { return candidatos; }
}