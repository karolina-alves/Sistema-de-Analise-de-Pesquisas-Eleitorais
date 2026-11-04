package sape.model;

import java.io.Serializable;

public abstract class ParametroGlobal implements Serializable {
    private String valor;


    public ParametroGlobal(){

    }
    public ParametroGlobal(String valor){

        this.valor = valor;
    }

    public String getValor(){
        return valor;
    }

    public void setValor(String valor){
        this.valor = valor;
    }

    //obriga as filhas a dizer qual parametro elas são
    public abstract String getTipoParametro();

    @Override
    public String toString(){
        return getTipoParametro() + ": " + valor;
    }

}
