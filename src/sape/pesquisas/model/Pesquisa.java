package sape.pesquisas.model;

import sape.model.Candidato;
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
    private List<Candidato> listaCandidatos;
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
        this.listaCandidatos = new ArrayList<>();
    }

    public void adicionarPergunta(Pergunta pergunta) {
        this.listaPerguntas.add(pergunta);
    }

    public void removerPergunta(Pergunta pergunta) {
        this.listaPerguntas.remove(pergunta);
    }

    public void associarRegiao(Regiao regiao) {
        this.listaRegioes.add(regiao);
    }

    public void removerRegiao(Regiao regiao) {
        this.listaRegioes.remove(regiao);
    }

    public void associarCandidato(Candidato candidato) {
        if (this.listaCandidatos == null) {
            this.listaCandidatos = new ArrayList<>();
        }
        this.listaCandidatos.add(candidato);
    }

    public void removerCandidato(Candidato candidato) {
        if (this.listaCandidatos != null) {
            this.listaCandidatos.remove(candidato);
        }
    }

    public double calcularPercentual() {
        if (qtdPrevistaEntrevistados == 0) return 0.0;
        return ((double) qtdRealizadaEntrevistados / qtdPrevistaEntrevistados) * 100.0;
    }

    public boolean validarMetaAmostral() {
        return qtdRealizadaEntrevistados >= qtdPrevistaEntrevistados;
    }

    // getters e setters existentes preservados
    public String getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDataInicio() { return dataInicio; }
    public void setDataInicio(String dataInicio) { this.dataInicio = dataInicio; }
    public String getDataFim() { return dataFim; }
    public void setDataFim(String dataFim) { this.dataFim = dataFim; }
    public int getQtdPrevistaEntrevistados() { return qtdPrevistaEntrevistados; }
    public void setQtdPrevistaEntrevistados(int qtdPrevistaEntrevistados) {
        this.qtdPrevistaEntrevistados = qtdPrevistaEntrevistados;
    }
    public CargoEnum getCargo() { return cargo; }
    public void setCargo(CargoEnum cargo) { this.cargo = cargo; }
    public SituacaoPesquisaEnum getSituacao() { return situacao; }
    public void setSituacao(SituacaoPesquisaEnum situacao) { this.situacao = situacao; }
    public TipoPesquisaEnum getTipoPesquisa() { return tipoPesquisa; }
    public void setTipoPesquisa(TipoPesquisaEnum tipoPesquisa) { this.tipoPesquisa = tipoPesquisa; }
    public PlanoAmostral getPlanoAmostral() { return planoAmostral; }
    public void setPlanoAmostral(PlanoAmostral planoAmostral) { this.planoAmostral = planoAmostral; }
    public List<Pergunta> getListaPerguntas() { return listaPerguntas; }
    public List<Regiao> getListaRegioes() { return listaRegioes; }
    public List<Candidato> getListaCandidatos() {
        if (this.listaCandidatos == null) {
            this.listaCandidatos = new ArrayList<>();
        }
        return listaCandidatos;
    }
    public Usuario getResponsavel() { return responsavel; }
    public int getQtdRealizadaEntrevistados() { return qtdRealizadaEntrevistados; }
    public void setQtdRealizadaEntrevistados(int qtdRealizadaEntrevistados) {
        this.qtdRealizadaEntrevistados = qtdRealizadaEntrevistados;
    }

    @Override
    public String toString() {
        return id + " - " + nome + " (" + situacao + ")";
    }
}