package sape.pesquisas.model;
import java.util.ArrayList;
import java.util.List;

public abstract class Pergunta {
    private String id;
    private String enunciado;
    private int ordem;
    protected List<OpcaoResposta> opcoes;



    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getEnunciado() {
        return enunciado;
    }
    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public int getOrdem() {
        return ordem;
    }
    public void setOrdem(int ordem) {
        this.ordem = ordem;
    }

    public List<OpcaoResposta> getOpcoes() {
        return opcoes;
    }
}