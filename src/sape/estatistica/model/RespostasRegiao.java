package sape.estatistica.model;

import java.util.List;
import sape.coleta.Resposta;
import sape.model.Regiao;

public class RespostasRegiao{
    private Regiao regiao;
    private List<Resposta> respostas;
    private int qntRespostas;
    
    public RespostasRegiao(Regiao regiao, Resposta resposta) {
        this.regiao = regiao;
        this.respostas.add(resposta);
        this.qntRespostas = 1;
    }

    public Regiao getRegiao() {
        return regiao;
    }

    public void addResposta(Resposta resposta){
        this.respostas.add(resposta);
        this.qntRespostas += 1;
    }
}