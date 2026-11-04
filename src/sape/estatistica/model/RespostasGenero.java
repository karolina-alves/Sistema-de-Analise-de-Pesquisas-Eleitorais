package sape.estatistica.model;

import java.util.List;
import sape.coleta.Resposta;
import sape.model.Genero;

public class RespostasGenero{
    private Genero genero;
    private List<Resposta> respostas;
    private int qntRespostas;

    public RespostasGenero(Genero genero, Resposta resposta) {
        this.genero = genero;
        this.respostas.add(resposta);
        this.qntRespostas = 1;
    }

    public Genero getGenero() {
        return genero;
    }

    public void addResposta(Resposta resposta){
        this.respostas.add(resposta);
        this.qntRespostas += 1;
    }
}