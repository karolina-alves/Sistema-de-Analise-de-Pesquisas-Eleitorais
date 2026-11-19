package sape.pesquisas.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Pergunta implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String enunciado;
    private int ordem;
    protected List<OpcaoResposta> opcoes;
    private boolean obrigatoria;

    public Pergunta(String id, String enunciado, int ordem) {
        this.id = id;
        this.enunciado = enunciado;
        this.ordem = ordem;
        this.opcoes = new ArrayList<>();
    }

    public boolean isObrigatoria() {return obrigatoria;}
    public void setObrigatoria(boolean obrigatoria) {this.obrigatoria = obrigatoria;}

    public List<OpcaoResposta> getOpcoes() {
        return opcoes;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Pergunta outra = (Pergunta) obj;

        if (this.id != null && outra.id != null) {
            return Objects.equals(this.id, outra.id);
        }

        if (this.id != null || outra.id != null) {
            return false;
        }

        return Objects.equals(this.enunciado, outra.enunciado);
    }

    @Override
    public int hashCode() {
        if (this.id != null) {
            return Objects.hash(this.id);
        }
        return Objects.hash(this.enunciado);
    }
    public void adicionarOpcao(OpcaoResposta opcao) {
        this.opcoes.add(opcao);
    }

    public String getId() { return id; }
    public String getEnunciado() { return enunciado; }
    public int getOrdem() { return ordem; }

    public void removerOpcao(OpcaoResposta opcao) {
        this.opcoes.remove(opcao);
    }

    @Override
    public String toString() {
        String tipo = (this instanceof PerguntaMultiplaEscolha) ? "Múltipla Escolha" : "Escolha Única";
        String obrig = obrigatoria ? " [Obrigatória]" : " [Opcional]";
        return ordem + ". " + enunciado + " (" + tipo + ")" + obrig;
    }
}