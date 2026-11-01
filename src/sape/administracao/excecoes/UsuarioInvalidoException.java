package sape.administracao.excecoes;

public class UsuarioInvalidoException extends Exception {
    public UsuarioInvalidoException(){
        super("Dados do usuário são inválidos.");
    }
    public UsuarioInvalidoException(String mensagem){
        super(mensagem);
    }
}
