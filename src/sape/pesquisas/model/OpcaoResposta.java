package sape.pesquisas.model;

public class OpcaoResposta {
    //atributos
    private int codigo;
    private String texto;
    private boolean neutraOuNula;


    //metodos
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