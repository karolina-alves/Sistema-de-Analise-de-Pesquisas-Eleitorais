package sape.pesquisas.model;

public class PlanoAmostral {
    private String descricao;
    private int metaMinimaPorEstrato;

    public PlanoAmostral(String descricao, int metaMinimaPorEstrato) {
        this.descricao = descricao;
        this.metaMinimaPorEstrato = metaMinimaPorEstrato;
    }

    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getMetaMinimaPorEstrato() {
        return metaMinimaPorEstrato;
    }
    public void setMetaMinimaPorEstrato(int metaMinimaPorEstrato) {
        this.metaMinimaPorEstrato = metaMinimaPorEstrato;
    }
}