package sape.coleta;
import sape.pesquisas.model.Pergunta;

import java.io.Serializable;

public class Resposta implements Serializable{
    private String id;
    private Pergunta pergunta;
    private String opcaoEscolhida;
    private String tipoResposta;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Pergunta getPergunta() {
        return pergunta;
    }

    public void setPergunta(Pergunta pergunta) {
        this.pergunta = pergunta;
    }

    public String getTipoResposta() {
        return tipoResposta;
    }

    public void setTipoResposta(String tipoResposta) {
        this.tipoResposta = tipoResposta;
    }

    public String getOpcaoEscolhida() {
        return opcaoEscolhida;
    }

    public void setOpcaoEscolhida(String opcaoEscolhida) {
        this.opcaoEscolhida = opcaoEscolhida;
    }

    public Resposta(String id, Pergunta pergunta, String opcaoEscolhida, String tipoResposta) {
        this.id = id;
        this.pergunta = pergunta;
        this.opcaoEscolhida = opcaoEscolhida;
        this.tipoResposta = tipoResposta;
    }

    public boolean isRespostaValida() {
        return "VALIDA".equalsIgnoreCase(this.tipoResposta);
    }
}