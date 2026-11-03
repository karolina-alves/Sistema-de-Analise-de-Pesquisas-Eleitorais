package sape.estatistica.model;

import java.util.List;
import sape.coleta.Resposta;
import sape.model.FaixaRenda;

public class RespostasFaixaRenda{
    private FaixaRenda faixaRenda;
    private List<Resposta> respostas;
    private int qntRespostas;

    public RespostasFaixaRenda(FaixaRenda faixaRenda, Resposta resposta) {
        this.faixaRenda = faixaRenda;
        this.respostas.add(resposta);
        this.qntRespostas = 1;
    }

    public FaixaRenda getFaixaRenda() {
        return faixaRenda;
    }

    public void addResposta(Resposta resposta){
        this.respostas.add(resposta);
        this.qntRespostas += 1;
    }
}