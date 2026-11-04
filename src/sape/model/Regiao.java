package sape.model;

public class Regiao extends ParametroGlobal{

    public Regiao(){
        super();
    }

    public Regiao(String valor){
        super(valor);
    }

    @Override
    public String getTipoParametro(){
        return "Região";
    }
}
