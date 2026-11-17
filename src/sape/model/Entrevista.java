package sape.model;
import sape.pesquisas.model.Pesquisa;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import java.io.Serializable;

public class Entrevista implements Serializable {
    private String id;
    private Pesquisa pesquisa;
    private LocalDateTime dataHora;
    private StatusEntrevista status;
    private Participante participante;
    private Entrevistador entrevistador;
    private List<Resposta> respostas;

    public Entrevistador getEntrevistador() {
        return entrevistador;
    }

    public void setEntrevistador(Entrevistador entrevistador) {
        this.entrevistador = entrevistador;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public StatusEntrevista getStatus() {
        return status;
    }

    public void setStatus(StatusEntrevista status) {
        this.status = status;
    }

    public Participante getParticipante() {
        return participante;
    }

    public void setParticipante(Participante participante) {
        this.participante = participante;
    }

    public List<Resposta> getRespostas() {
        return respostas;
    }

    public void setRespostas(List<Resposta> respostas) {
        this.respostas = respostas;
    }

    public Pesquisa getPesquisa() {return pesquisa;}

    public void setPesquisa(Pesquisa pesquisa) {this.pesquisa = pesquisa;}

    public Entrevista(String id, Pesquisa pesquisa, Participante participante, Entrevistador entrevistador) {
        this.id = id;
        this.pesquisa = pesquisa;
        this.participante = participante;
        this.entrevistador = entrevistador;
        this.dataHora = LocalDateTime.now();
        this.status = StatusEntrevista.EM_ANDAMENTO;
        this.respostas = new ArrayList<>();
    }

    public void registrarResposta(Resposta resposta) {
        if (this.status == StatusEntrevista.CONCLUIDA) {
            throw new IllegalStateException("Não é possível alterar uma entrevista já concluída.");
        }
        this.respostas.add(resposta);
    }

    public void finalizarEntrevista() {
        if (this.respostas.isEmpty()) {
            throw new IllegalStateException("A entrevista não possui respostas e não pode ser concluída.");
        }
        this.status = StatusEntrevista.CONCLUIDA;
    }

    public void cancelarEntrevista() {
        this.status = StatusEntrevista.CANCELADA;
    }
}
