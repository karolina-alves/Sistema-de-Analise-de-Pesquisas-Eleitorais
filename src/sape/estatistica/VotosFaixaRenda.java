package sape.estatistica;

import java.util.ArrayList;
import java.util.List;

public class VotosFaixaRenda{
    private List<FaixaRenda> listaFaixaRenda;
    private int[] votos;

    public VotosFaixaRenda(List<FaixaRenda> listaFaixaRenda, int[] votos) {
        this.listaFaixaRenda = listaFaixaRenda;
        this.votos = votos;
    }

    public int getVotoPorFaixaRenda(FaixaRenda faixaRenda){
        for (int i = 0; i < this.listaFaixaRenda.size(); i++) {
            if (faixaRenda == listaFaixaRenda.get(i)){
                return votos[i];
            }
        }
    }
}