package sape.administracao.excecoes;

public class ParametroInvalidoException extends Exception {
    public ParametroInvalidoException(){
        super("Parâmetro inválido.");
    }

    public ParametroInvalidoException(String mensagem){
        super(mensagem);
    }
}
