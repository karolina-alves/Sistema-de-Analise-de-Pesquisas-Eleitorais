package sape.estatistica.model;

import java.util.List;
import sape.coleta.Resposta;
import sape.model.FaixaEtaria;

public class RespostasFaixaEtaria{
    private FaixaEtaria faixaEtaria;
    private List<Resposta> respostas;
    private int qntRespostas;

    public RespostasFaixaEtaria(FaixaEtaria faixaEtaria, Resposta resposta) {
        this.faixaEtaria = faixaEtaria;
        this.respostas.add(resposta);
        this.qntRespostas = 1;
    }

    public FaixaEtaria getFaixaEtaria() {
        return faixaEtaria;
    }

    public void addResposta(Resposta resposta){
        this.respostas.add(resposta);
        this.qntRespostas += 1;
    }
}