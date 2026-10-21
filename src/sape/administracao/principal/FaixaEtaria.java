package sape.administracao.principal;

public class FaixaEtaria extends ParametroGlobal{
    private String faixaEtaria;

    public FaixaEtaria(String faixaEtaria){
        this.faixaEtaria = faixaEtaria;
    }
    public String getFaixaEtaria(){
        return "faixa etaria: " +faixaEtaria;
    }

    public void setFaixaEtaria(String faixaEtaria){
        this.faixaEtaria = faixaEtaria;
    }
}