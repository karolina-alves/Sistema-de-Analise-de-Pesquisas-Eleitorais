package sape.model;

public class Genero extends ParametroGlobal{
    public Genero(){
        super();
    }

    public Genero(String valor){
        super(valor);
    }

    @Override
    public String getTipoParametro(){
        return "Gênero";
    }
}
