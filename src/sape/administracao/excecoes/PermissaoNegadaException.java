package sape.administracao.excecoes;

public class PermissaoNegadaException extends Exception {
    public PermissaoNegadaException(){
        super("Você não tem permissão para realizar esta ação.");
    }
    public PermissaoNegadaException(String mensagem){
        super(mensagem);
    }
}
