package sape.coleta.excecoes;

public class PerguntaObrigatoriaSemRespostaException extends RuntimeException{
    public PerguntaObrigatoriaSemRespostaException(String mensagem){
        super(mensagem);
    }
}
