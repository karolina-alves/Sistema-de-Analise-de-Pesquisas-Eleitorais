package sape.coleta;
package sape.model;

import java.io.Serializable;

public class Participante implements Serializable{
    private String id;
    private Genero genero;
    private FaixaEtaria faixaEtaria;
    private Escolaridade escolaridade;
    private FaixaRenda faixaRenda;
    private Regiao regiao;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public FaixaEtaria getFaixaEtaria() {
        return faixaEtaria;
    }

    public void setFaixaEtaria(FaixaEtaria faixaEtaria) {
        this.faixaEtaria = faixaEtaria;
    }

    public Escolaridade getEscolaridade() {
        return escolaridade;
    }

    public void setEscolaridade(Escolaridade escolaridade) {
        this.escolaridade = escolaridade;
    }

    public FaixaRenda getFaixaRenda() {
        return faixaRenda;
    }

    public void setFaixaRenda(FaixaRenda faixaRenda) {
        this.faixaRenda = faixaRenda;
    }

    public Regiao getRegiao() {
        return regiao;
    }

    public void setRegiao(Regiao regiao) {
        this.regiao = regiao;
    }

    public Participante(String id, Genero genero, FaixaEtaria faixaEtaria,
                        Escolaridade escolaridade, FaixaRenda faixaRenda, Regiao regiao) {
        this.id = id;
        this.genero = genero;
        this.faixaEtaria = faixaEtaria;
        this.escolaridade = escolaridade;
        this.faixaRenda = faixaRenda;
        this.regiao = regiao;
    }
}