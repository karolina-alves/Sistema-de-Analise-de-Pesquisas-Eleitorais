package sape.coleta;

public class Participante {
    private String id;
    private Genero genero;
    private FaixaEtaria faixaEtaria;
    private Escolaridade escolaridade;
    private FaixaRenda faixaRenda;
    private Regiao regiao;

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