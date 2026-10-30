package sape.estatistica;

import java.util.ArrayList;
import java.util.List;

public class VotosGenero{
    private List<Genero> listaGenero;
    private int[] votos;

    public VotosGenero(List<Genero> listaGenero, int[] votos) {
        this.listaGenero = listaGenero;
        this.votos = votos;
    }

    public int getVotoPorGenero(Genero genero){
        for (int i = 0; i < this.listaGenero.size(); i++) {
            if (genero == listaGenero.get(i)){
                return votos[i];
            }
        }
    }
}