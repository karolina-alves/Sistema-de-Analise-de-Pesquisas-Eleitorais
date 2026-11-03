package sape.model;

public class FaixaRenda extends ParametroGlobal {
    public FaixaRenda(){
        super();
    }
    public FaixaRenda(String valor){
        super(valor);
    }

    @Override
    public String getTipoParametro(){
        return "Faixa de Renda";
    }
}
