package sape.pesquisas.excecoes;

public class PersistenciaPesquisaException extends Exception {
    public PersistenciaPesquisaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}