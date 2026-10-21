package sape.administracao.principal;

public class Usuario {
    private String nome;
    private String email;
    private String senha;
    private boolean ativo;
    private List<Perfil> perfil;

    //construtor
    public Usuario(String nome, String email, String senha){
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.ativo = true;
        this.perfis = new ArrayList<>();

    }

    public void adicionarPerfil(perfil: Perfil){
        this.perfis.add(perfil);
    }
    public void removerPerfil(perfil: Perfil){
        this.perfis.remove(perfil);
    }
}
