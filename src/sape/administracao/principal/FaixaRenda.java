package sape.administracao.principal;

public class FaixaRenda extends ParametroGlobal{
    private String faixaRenda;

    public FaixaRenda(String faixaRenda){
        this.faixaRenda = faixaRenda;
    }

    public String getFaixaRenda(){
        return "Faixa de renda: " + faixaRenda;
    }
    public void setFaixaRenda(String faixaRenda){
        this.faixaRenda = faixaRenda;
    }
}
