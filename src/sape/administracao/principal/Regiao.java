package sape.administracao.principal;

public class Regiao extends ParametroGlobl{
    private String regiao;

    public Regiao(String regiao){
        this.regiao = regiao;
    }

    public getRegiao(String regiao){
        return "Região: " + regiao;
    }
    public void setRegiao(String regiao) {
        this.regiao = regiao;
    }
}
