package sape.coleta;

public class Entrevistador {
    private String id;
    private String nome;
    private Pesquisador pesquisador;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Entrevistador(String id, String nome, Pesquisador pesquisador) {
        this.id = id;
        this.nome = nome;
        this.pesquisador = pesquisador;
    }
}