package sape.estatistica.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import sape.model.Entrevista;
import sape.model.Participante;
import sape.model.Resposta;

public class Analise {
    private static List<ResultadoPesquisa> listaResultadoPesquisa = new ArrayList<>();

    public Analise(List<Entrevista> entrevistas) {
        if (entrevistas == null) return;
        listaResultadoPesquisa.clear();

        for (Entrevista entrevistado : entrevistas) {
            if (entrevistado == null || entrevistado.getPesquisa() == null) continue;

            boolean idPesquisaExiste = false;
            String idPesquisa = entrevistado.getPesquisa().getId();

            for (int i = 0; i < listaResultadoPesquisa.size(); i++) {
                if (Objects.equals(listaResultadoPesquisa.get(i).getIdPesquisa(), idPesquisa)) {
                    IteraColeta(entrevistado, listaResultadoPesquisa.get(i));
                    idPesquisaExiste = true;
                    break;
                }
            }

            if (!idPesquisaExiste) {
                ResultadoPesquisa novoResultado = new ResultadoPesquisa(idPesquisa);
                listaResultadoPesquisa.add(novoResultado);
                IteraColeta(entrevistado, novoResultado);
            }
        }
    }

    private void IteraColeta(Entrevista entrevista, ResultadoPesquisa resultadoPesquisa) {
        Participante participante = entrevista.getParticipante();
        if (participante == null || entrevista.getRespostas() == null) return;

        for (Resposta resposta : entrevista.getRespostas()) {
            resultadoPesquisa.addRespostaEscolaridade(resposta, participante.getEscolaridade());
            resultadoPesquisa.addRespostaFaixaEtaria(resposta, participante.getFaixaEtaria());
            resultadoPesquisa.addRespostaFaixaRenda(resposta, participante.getFaixaRenda());
            resultadoPesquisa.addRespostaGenero(resposta, participante.getGenero());
            resultadoPesquisa.addRespostaRegiao(resposta, participante.getRegiao());
        }
    }
}