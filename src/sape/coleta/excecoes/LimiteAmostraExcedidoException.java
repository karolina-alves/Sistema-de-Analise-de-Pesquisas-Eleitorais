package sape.coleta.excecoes;

public class LimiteAmostraExcedidoException extends RuntimeException{
    public LimiteAmostraExcedidoException(String mensagem){
        super(mensagem);
    }
}
