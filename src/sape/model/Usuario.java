package sape.model;

import sape.util.Perfil;

import java.util.ArrayList;
import java.util.List;

public class Usuario extends Pessoa{
    private String email;
    private String senha;
    private boolean ativo;
    private List<Perfil> perfis;

    public Usuario(){
        super();
        this.perfis = new ArrayList<>();

    }

    public Usuario(String nome, String email, String senha, List<Perfil> perfis){
        super(nome);
        this.email = email;
        this.senha = senha;
        this.ativo = true;
        this.perfis = new ArrayList<>(perfis);

    }

    /// @param perfil
    public void adicionarPerfil(Perfil perfil){
        if(!this.perfis.contains(perfil)){
            this.perfis.add(perfil);
        }
    }

    public void removerPerfil(Perfil perfil){
        this.perfis.remove(perfil);
    }

    public boolean temPerfil(Perfil perfil){
        return this.perfis.contains(perfil);
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getSenha(){
        return senha;
    }

    public void setSenha(String senha){
        this.senha = senha;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public List<Perfil> getPerfis(){
        return perfis;
    }
    public void setPerfis(List<Perfil> perfis){
        this.perfis = perfis;
    }

    @Override
    public String descricaoPapel(){
        return "Usuário do sistema logado com o e-mail: " + this.email;
    }
}


