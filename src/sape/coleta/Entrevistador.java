package sape.coleta;

public class Entrevistador {
    private String id;
    private String nome;
    private Pesquisador pesquisador;

    public Entrevistador(String id, String nome, Pesquisador pesquisador) {
        this.id = id;
        this.nome = nome;
        this.pesquisador = pesquisador;
    }
}