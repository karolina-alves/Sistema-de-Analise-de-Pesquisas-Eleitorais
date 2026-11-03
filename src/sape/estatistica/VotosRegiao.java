package sape.estatistica;

import java.util.ArrayList;
import java.util.List;

public class VotosRegiao{
    private List<Regiao> listaRegiao;
    private int[] votos;

    public VotosRegiao(List<Regiao> listaRegiao, int[] votos) {
        this.listaRegiao = listaRegiao;
        this.votos = votos;
    }

    public int getVotoPorRegiao(Regiao regiao){
        for (int i = 0; i < this.listaRegiao.size(); i++) {
            if (regiao == listaRegiao.get(i)){
                return votos[i];
            }
        }
    }
}