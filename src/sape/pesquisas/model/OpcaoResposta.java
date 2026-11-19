package sape.pesquisas.model;
import java.io.Serializable;

public class OpcaoResposta implements Serializable {
    private static final long serialVersionUID = 1L;

    private int codigo;
    private String texto;
    private boolean neutraOuNula;

    public OpcaoResposta(int codigo, String texto, boolean neutraOuNula) {
        this.codigo = codigo;
        this.texto = texto;
        this.neutraOuNula = neutraOuNula;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public boolean isNeutraOuNula() { return neutraOuNula; }
    public void setNeutraOuNula(boolean neutraOuNula) { this.neutraOuNula = neutraOuNula; }

    @Override
    public String toString() {
        return codigo + " - " + texto + (neutraOuNula ? " (Neutra/Nula)" : "");
    }
}