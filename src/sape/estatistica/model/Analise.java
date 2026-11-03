package sape.estatistica.model;

import java.util.List;
import sape.coleta.Entrevista;
import sape.coleta.Participante;
import sape.coleta.Resposta;

public class Analise {
    private static List<ResultadoPesquisa> listaResultadoPesquisa;

    public Analise(List<Entrevista> entrevista) {
        for(Entrevista entrevistado: entrevista){
            int idPesquisaExiste = 0;
            int idPesquisa = entrevistado.getPesquisa.getId();

            for(int i = 0; i < listaResultadoPesquisa.size(); i++){
                if(listaResultadoPesquisa.get(i).getIdPesquisa() == idPesquisa){
                    IteraColeta(entrevistado, listaResultadoPesquisa.get(i));
                    idPesquisaExiste = 1;
                }
            }

            if (idPesquisaExiste == 0){
                listaResultadoPesquisa.add(new ResultadoPesquisa(idPesquisa));
                IteraColeta(entrevistado, listaResultadoPesquisa.get(listaResultadoPesquisa.size() - 1));
            }
        }
    }

    private void IteraColeta(Entrevista entrevista, ResultadoPesquisa resultadoPesquisa){
        Participante participante = entrevista.getParticipante();
        for (Resposta resposta: entrevista.getRespostas()){
            resultadoPesquisa.addRespostaEscolaridade(resposta, participante.getEscolaridade());
            resultadoPesquisa.addRespostaFaixaEtaria(resposta, participante.getFaixaEtaria());
            resultadoPesquisa.addRespostaFaixaRenda(resposta, participante.getFaixaRenda());
            resultadoPesquisa.addRespostaGenero(resposta, participante.getGenero());
            resultadoPesquisa.addRespostaRegiao(resposta, participante.getRegiao());
        }
    }
}
