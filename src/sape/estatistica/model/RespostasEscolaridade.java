package sape.estatistica.model;

import java.util.List;
import sape.coleta.Resposta;
import sape.model.Escolaridade;

public class RespostasEscolaridade{
    private Escolaridade escolaridade;
    private List<Resposta> respostas;
    private int qntRespostas;

    public RespostasEscolaridade(Escolaridade escolaridade, Resposta resposta) {
        this.escolaridade = escolaridade;
        this.respostas.add(resposta);
        this.qntRespostas = 1;
    }

    public Escolaridade getEscolaridade() {
        return escolaridade;
    }

    public void addResposta(Resposta resposta){
        this.respostas.add(resposta);
        this.qntRespostas += 1;
    }
}