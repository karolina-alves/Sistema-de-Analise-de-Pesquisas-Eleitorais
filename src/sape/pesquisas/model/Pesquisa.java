package sape.pesquisas.model;

import sape.model.Regiao;
import sape.model.Usuario;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Pesquisa implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String nome;
    private String dataInicio;
    private String dataFim;
    private int qtdPrevistaEntrevistados;
    private int qtdRealizadaEntrevistados;
    private CargoEnum cargo;
    private SituacaoPesquisaEnum situacao;
    private TipoPesquisaEnum tipoPesquisa;

    private PlanoAmostral planoAmostral;
    private List<Pergunta> listaPerguntas;
    private List<Regiao> listaRegioes;
    private Usuario responsavel;

    public Pesquisa(String id, String nome, String dataInicio, String dataFim,
                    int qtdPrevistaEntrevistados, CargoEnum cargo,
                    TipoPesquisaEnum tipoPesquisa, Usuario responsavel) {
        this.id = id;
        this.nome = nome;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.qtdPrevistaEntrevistados = qtdPrevistaEntrevistados;
        this.qtdRealizadaEntrevistados = 0;
        this.cargo = cargo;
        this.tipoPesquisa = tipoPesquisa;
        this.situacao = SituacaoPesquisaEnum.PLANEJADA;
        this.responsavel = responsavel;
        this.listaPerguntas = new ArrayList<>();
        this.listaRegioes = new ArrayList<>();
    }

    public void adicionarPergunta(Pergunta pergunta) {
        this.listaPerguntas.add(pergunta);
    }

    public void associarRegiao(Regiao regiao) {
        this.listaRegioes.add(regiao);
    }

    public double calcularPercentual() {
        if (qtdPrevistaEntrevistados == 0) return 0.0;
        return ((double) qtdRealizadaEntrevistados / qtdPrevistaEntrevistados) * 100.0;
    }

    public boolean validarMetaAmostral() {
        return qtdRealizadaEntrevistados >= qtdPrevistaEntrevistados;
    }

    // getters e setters
    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getDataInicio() { return dataInicio; }
    public String getDataFim() { return dataFim; }
    public int getQtdPrevistaEntrevistados() { return qtdPrevistaEntrevistados; }
    public CargoEnum getCargo() { return cargo; }
    public SituacaoPesquisaEnum getSituacao() { return situacao; }
    public void setSituacao(SituacaoPesquisaEnum situacao) { this.situacao = situacao; }
    public TipoPesquisaEnum getTipoPesquisa() { return tipoPesquisa; }
    public PlanoAmostral getPlanoAmostral() { return planoAmostral; }
    public void setPlanoAmostral(PlanoAmostral planoAmostral) { this.planoAmostral = planoAmostral; }
    public List<Pergunta> getListaPerguntas() { return listaPerguntas; }
    public List<Regiao> getListaRegioes() { return listaRegioes; }
    public Usuario getResponsavel() { return responsavel; }
    public int getQtdRealizadaEntrevistados() { return qtdRealizadaEntrevistados; }
    public void setQtdRealizadaEntrevistados(int qtdRealizadaEntrevistados) {
        this.qtdRealizadaEntrevistados = qtdRealizadaEntrevistados;
    }
}