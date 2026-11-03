package sape.model;

public class FaixaEtaria extends ParametroGlobal{

    public FaixaEtaria(){
        super();
    }
    public FaixaEtaria(String valor){
        super(valor);
    }

    @Override
    public String getTipoParametro(){
        return "Faixa Etária";
    }
}
