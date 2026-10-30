package sape.estatistica;

import java.util.ArrayList;
import java.util.List;

public class VotosFaixaEtaria{
    private List<FaixaEtaria> listaFaixaEtaria;
    private int[] votos;

    public VotosFaixaEtaria(List<FaixaEtaria> listaFaixaEtaria, int[] votos) {
        this.listaFaixaEtaria = listaFaixaEtaria;
        this.votos = votos;
    }

    public int getVotoPorFaixaEtaria(FaixaEtaria faixaEtaria){
        for (int i = 0; i < this.listaFaixaEtaria.size(); i++) {
            if (faixaEtaria == listaFaixaEtaria.get(i)){
                return votos[i];
            }
        }
    }
}