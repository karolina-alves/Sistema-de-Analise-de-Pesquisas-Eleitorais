package sape.coleta;

public class Resposta {
    private String id;
    private Pergunta pergunta;
    private String opcaoEscolhida;
    private String tipoResposta;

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