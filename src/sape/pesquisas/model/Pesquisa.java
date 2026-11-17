package sape.pesquisas.model;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Pesquisa implements Serializable{
    private String id;
    private String nome;
    private String dataInicio;
    private String dataFim;
    private int qtdPrevistaEntrevistados;
    private int qtdRealizadaEntrevistados;
    private CargoEnum cargo;
    private SituacaoPesquisaEnum situacao;
    private TipoPesquisaEnum tipoPesquisa;

    // Agregações e Composições
    private PlanoAmostral planoAmostral;
    private List<Pergunta> listaPerguntas;

    public Pesquisa(String id, String nome, String dataInicio, String dataFim,
                    int qtdPrevistaEntrevistados, CargoEnum cargo,
                    TipoPesquisaEnum tipoPesquisa) {
        this.id = id;
        this.nome = nome;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.qtdPrevistaEntrevistados = qtdPrevistaEntrevistados;
        this.qtdRealizadaEntrevistados = 0;
        this.cargo = cargo;
        this.tipoPesquisa = tipoPesquisa;
        this.situacao = SituacaoPesquisaEnum.PLANEJADA;
        this.listaPerguntas = new ArrayList<>();
    }


    //getters e setters
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDataInicio() {
        return dataInicio;
    }
    public void setDataInicio(String dataInicio) {
        this.dataInicio = dataInicio;
    }

    public String getDataFim() {
        return dataFim;
    }
    public void setDataFim(String dataFim) {
        this.dataFim = dataFim;
    }

    public int getQtdPrevistaEntrevistados() {
        return qtdPrevistaEntrevistados;
    }
    public void setQtdPrevistaEntrevistados(int qtdPrevistaEntrevistados) {
        this.qtdPrevistaEntrevistados = qtdPrevistaEntrevistados;
    }

    public int getQtdRealizadaEntrevistados() {
        return qtdRealizadaEntrevistados;
    }
    public void setQtdRealizadaEntrevistados(int qtdRealizadaEntrevistados) {
        this.qtdRealizadaEntrevistados = qtdRealizadaEntrevistados;
    }

    public CargoEnum getCargo() {
        return cargo;
    }
    public void setCargo(CargoEnum cargo) {
        this.cargo = cargo;
    }

    public SituacaoPesquisaEnum getSituacao() {
        return situacao;
    }
    public void setSituacao(SituacaoPesquisaEnum situacao) {
        this.situacao = situacao;
    }

    public TipoPesquisaEnum getTipoPesquisa() {
        return tipoPesquisa;
    }
    public void setTipoPesquisa(TipoPesquisaEnum tipoPesquisa) {
        this.tipoPesquisa = tipoPesquisa;
    }

    public PlanoAmostral getPlanoAmostral() {
        return planoAmostral;
    }
    public void setPlanoAmostral(PlanoAmostral planoAmostral) {
        this.planoAmostral = planoAmostral;
    }

    public List<Pergunta> getListaPerguntas() {
        return listaPerguntas;
    }

}