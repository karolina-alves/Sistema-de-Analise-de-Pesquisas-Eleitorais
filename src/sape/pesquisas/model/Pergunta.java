package sape.pesquisas.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class Pergunta implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String enunciado;
    private int ordem;
    protected List<OpcaoResposta> opcoes;

    public Pergunta(String id, String enunciado, int ordem) {
        this.id = id;
        this.enunciado = enunciado;
        this.ordem = ordem;
        this.opcoes = new ArrayList<>();
    }

    public void adicionarOpcao(OpcaoResposta opcao) {
        this.opcoes.add(opcao);
    }

    public String getId() { return id; }
    public String getEnunciado() { return enunciado; }
    public int getOrdem() { return ordem; }
    public List<OpcaoResposta> getOpcoes() { return opcoes; }
}