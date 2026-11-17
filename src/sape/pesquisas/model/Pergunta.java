package sape.pesquisas.model;
import java.util.List;
import java.util.Objects;
import java.io.Serializable;

public abstract class Pergunta implements Serializable {
    private String id;
    private String enunciado;
    private int ordem;
    protected List<OpcaoResposta> opcoes;
    private boolean obrigatoria;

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
}