package sape.model;

public class Escolaridade extends ParametroGlobal{
    public Escolaridade(){
        super();
    }
    public Escolaridade(String valor){
        super(valor);
    }

    @Override
    public String getTipoParametro(){
        return "Escolaridade";
    }
}
