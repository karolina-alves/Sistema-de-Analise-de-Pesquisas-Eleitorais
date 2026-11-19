package sape.model;

public class Genero extends ParametroGlobal{
    public Genero(){
        super();
    }
    public Genero(String valor){
        super(valor);
    }
    public String getTipoParametro(){
        return "Genero";
    }
}
