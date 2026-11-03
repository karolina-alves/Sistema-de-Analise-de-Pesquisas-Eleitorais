package sape.pesquisas.model;

public class OpcaoResposta {
    private int codigo;
    private String texto;
    private boolean neutraOuNula;


    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTexto() {
        return texto;
    }
    public void setTexto(String texto) {
        this.texto = texto;
    }
}