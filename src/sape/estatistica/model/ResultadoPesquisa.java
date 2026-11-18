package sape.estatistica.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import sape.model.Resposta;
import sape.model.Escolaridade;
import sape.model.FaixaEtaria;
import sape.model.FaixaRenda;
import sape.model.Genero;
import sape.model.Regiao;

public class ResultadoPesquisa {
    private String idPesquisa;
    private List<RespostasRegiao> respostasRegiao;
    private List<RespostasGenero> respostasGenero;
    private List<RespostasFaixaEtaria> respostasFaixaEtaria;
    private List<RespostasEscolaridade> respostasEscolaridade;
    private List<RespostasFaixaRenda> respostasFaixaRenda;
    private int respostasTotal;

    public ResultadoPesquisa(String id) {
        this.idPesquisa = id;
        this.respostasRegiao = new ArrayList<>();
        this.respostasGenero = new ArrayList<>();
        this.respostasFaixaEtaria = new ArrayList<>();
        this.respostasEscolaridade = new ArrayList<>();
        this.respostasFaixaRenda = new ArrayList<>();
        this.respostasTotal = 0;
    }

    public String getIdPesquisa() {
        return idPesquisa;
    }

    public void setIdPesquisa(String idPesquisa) {
        this.idPesquisa = idPesquisa;
    }

    public List<RespostasRegiao> getRespostasRegiao() {
        return respostasRegiao;
    }

    public void addRespostaRegiao(Resposta resposta, Regiao regiao) {
        for (RespostasRegiao item : respostasRegiao) {
            if (Objects.equals(regiao, item.getRegiao())) {
                item.addResposta(resposta);
                return;
            }
        }
        this.respostasRegiao.add(new RespostasRegiao(regiao, resposta));
    }

    public List<RespostasGenero> getRespostasGenero() {
        return respostasGenero;
    }

    public void addRespostaGenero(Resposta resposta, Genero genero) {
        for (RespostasGenero item : respostasGenero) {
            if (Objects.equals(genero, item.getGenero())) {
                item.addResposta(resposta);
                return;
            }
        }
        this.respostasGenero.add(new RespostasGenero(genero, resposta));
    }

    public List<RespostasFaixaEtaria> getRespostasFaixaEtaria() {
        return respostasFaixaEtaria;
    }

    public void addRespostaFaixaEtaria(Resposta resposta, FaixaEtaria faixaEtaria) {
        for (RespostasFaixaEtaria item : respostasFaixaEtaria) {
            if (Objects.equals(faixaEtaria, item.getFaixaEtaria())) {
                item.addResposta(resposta);
                return;
            }
        }
        this.respostasFaixaEtaria.add(new RespostasFaixaEtaria(faixaEtaria, resposta));
    }

    public List<RespostasFaixaRenda> getRespostasFaixaRenda() {
        return respostasFaixaRenda;
    }

    public void addRespostaFaixaRenda(Resposta resposta, FaixaRenda faixaRenda) {
        for (RespostasFaixaRenda item : respostasFaixaRenda) {
            if (Objects.equals(faixaRenda, item.getFaixaRenda())) {
                item.addResposta(resposta);
                return;
            }
        }
        this.respostasFaixaRenda.add(new RespostasFaixaRenda(faixaRenda, resposta));
    }

    public List<RespostasEscolaridade> getRespostasEscolaridade() {
        return respostasEscolaridade;
    }

    public void addRespostaEscolaridade(Resposta resposta, Escolaridade escolaridade) {
        for (RespostasEscolaridade item : respostasEscolaridade) {
            if (Objects.equals(escolaridade, item.getEscolaridade())) {
                item.addResposta(resposta);
                return;
            }
        }
        this.respostasEscolaridade.add(new RespostasEscolaridade(escolaridade, resposta));
    }

    public int getRespostasTotal() {
        return respostasTotal;
    }

    public void setRespostasTotal(int respostasTotal) {
        this.respostasTotal = respostasTotal;
    }

    public void addRespostasTotal() {
        this.respostasTotal += 1;
    }
}