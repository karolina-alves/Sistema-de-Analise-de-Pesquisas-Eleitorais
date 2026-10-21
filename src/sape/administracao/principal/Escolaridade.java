package sape.administracao.principal;

public class Escolaridade extends ParametroGlobal{
    private String escolaridade;

    public Escolaridade(String escolaridade){
        this.escolaridade = escolaridade;
    }

    public String getEscolaridade(){
        return "Escolaridade: " + escolaridade;
    }

    public void setEscolaridade(String escolaridade){
        this.escolaridade = this.escolaridade;
    }
}
