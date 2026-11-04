package sape.coleta.excecoes;

public class EntrevistaDuplicadaException extends RuntimeException {
    public EntrevistaDuplicadaException(String mensagem){
        super(mensagem);
    }
}
