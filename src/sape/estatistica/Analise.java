package sape.estatistica;

import java.util.List;

public class Analise {
    private int idPesquisa;
    private List<ResultadoCandidato> listaResultadoCandidatos;

    public Analise(Lista<Entrevista> entrevista) {
        IteraPesquisa(entrevista);
    }

    public void IteraColeta(Lista<Entrevista> entrevista){
        this.idPesquisa = entrevista.getId();
    }
}
