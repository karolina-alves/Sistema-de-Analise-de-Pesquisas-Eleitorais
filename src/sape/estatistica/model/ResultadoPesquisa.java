package sape.estatistica.model;

import java.util.ArrayList;
import java.util.List;
import sape.coleta.Resposta;
import sape.model.Escolaridade;
import sape.model.FaixaEtaria;
import sape.model.FaixaRenda;
import sape.model.Genero;
import sape.model.Regiao;

public class ResultadoPesquisa {
    private int idPesquisa;
    private List<RespostasRegiao> respostasRegiao;
    private List<RespostasGenero> respostasGenero;
    private List<RespostasFaixaEtaria> respostasFaixaEtaria;
    private List<RespostasEscolaridade> respostasEscolaridade;
    private List<RespostasFaixaRenda> respostasFaixaRenda;
    private int respostasTotal;

    public ResultadoPesquisa(int id) {
        this.idPesquisa = id;
        this.respostasRegiao = new ArrayList<>();
        this.respostasGenero = new ArrayList<>();
        this.respostasFaixaEtaria = new ArrayList<>();
        this.respostasEscolaridade = new ArrayList<>();
        this.respostasFaixaRenda = new ArrayList<>();
        this.respostasTotal = 0;
    }

    public int getIdPesquisa() {
        return idPesquisa;
    }
    public void setIdPesquisa(int idPesquisa) {
        this.idPesquisa = idPesquisa;
    }

    public List<RespostasRegiao> getRespostasRegiao() {
        return respostasRegiao;
    }    
    public void addRespostaRegiao(Resposta resposta, Regiao regiao){
        int regiaoExiste = 0;
        for (int i = 0; i < respostasRegiao.size(); i++){
            if (regiao == this.respostasRegiao.get(i).getRegiao()){
                this.respostasRegiao.get(i).addResposta(resposta);
                regiaoExiste = 1;
            }
        }
        if (regiaoExiste == 0){
            this.respostasRegiao.add(new RespostasRegiao(regiao, resposta));
        }
    }

    public List<RespostasGenero> getRespostasGenero() {
        return respostasGenero;
    }
    public void addRespostaGenero(Resposta resposta, Genero genero){
        int generoExiste = 0;
        for (int i = 0; i < respostasGenero.size(); i++){
            if (genero == this.respostasGenero.get(i).getGenero()){
                this.respostasGenero.get(i).addResposta(resposta);
                generoExiste = 1;
            }
        }
        if (generoExiste == 0){
            this.respostasGenero.add(new RespostasGenero(genero, resposta));
        }
    }

    public List<RespostasFaixaEtaria> getRespostasFaixaEtaria() {
        return respostasFaixaEtaria;
    }
    public void addRespostaFaixaEtaria(Resposta resposta, FaixaEtaria faixaEtaria){
        int faixaEtariaExiste = 0;
        for (int i = 0; i < respostasFaixaEtaria.size(); i++){
            if (faixaEtaria == this.respostasFaixaEtaria.get(i).getFaixaEtaria()){
                this.respostasFaixaEtaria.get(i).addResposta(resposta);
                faixaEtariaExiste = 1;
            }
        }
        if (faixaEtariaExiste == 0){
            this.respostasFaixaEtaria.add(new RespostasFaixaEtaria(faixaEtaria, resposta));
        }
    }    
    
    public List<RespostasFaixaRenda> getRespostasFaixaRenda() {
        return respostasFaixaRenda;
    }
    public void addRespostaFaixaRenda(Resposta resposta, FaixaRenda faixaRenda){
        int faixaRendaExiste = 0;
        for (int i = 0; i < respostasFaixaRenda.size(); i++){
            if (faixaRenda == this.respostasFaixaRenda.get(i).getFaixaRenda()){
                this.respostasFaixaRenda.get(i).addResposta(resposta);
                faixaRendaExiste = 1;
            }
        }
        if (faixaRendaExiste == 0){
            this.respostasFaixaRenda.add(new RespostasFaixaRenda(faixaRenda, resposta));
        }
    }

    public List<RespostasEscolaridade> getRespostasEscolaridade() {
        return respostasEscolaridade;
    }
    public void addRespostaEscolaridade(Resposta resposta, Escolaridade escolaridade){
        int escolaridadeExiste = 0;
        for (int i = 0; i < respostasEscolaridade.size(); i++){
            if (escolaridade == this.respostasEscolaridade.get(i).getEscolaridade()){
                this.respostasEscolaridade.get(i).addResposta(resposta);
                escolaridadeExiste = 1;
            }
        }
        if (escolaridadeExiste == 0){
            this.respostasEscolaridade.add(new RespostasEscolaridade(escolaridade, resposta));
        }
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