package sape.estatistica;

import java.util.ArrayList;
import java.util.List;

public class VotosEscolaridade{
    private List<Escolaridade> listaEscolaridade;
    private int[] votos;

    public VotosEscolaridade(List<Escolaridade> listaEscolaridade, int[] votos) {
        this.listaEscolaridade = listaEscolaridade;
        this.votos = votos;
    }

    public int getVotoPorEscolaridade(Escolaridade escolaridade){
        for (int i = 0; i < this.listaEscolaridade.size(); i++) {
            if (escolaridade == listaEscolaridade.get(i)){
                return votos[i];
            }
        }
    }
}