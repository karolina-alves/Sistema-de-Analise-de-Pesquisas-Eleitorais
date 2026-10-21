package sape.administracao.principal;

public class Genero extends ParametroGlobal{
    private String genero;

    public Genero(String genero){
        this.genero = genero;
    }

    public String getGenero(){
        return "Gênero: " + genero;
    }

    public void setGenero(String genero){
        this.genero = genero;
    }
}
