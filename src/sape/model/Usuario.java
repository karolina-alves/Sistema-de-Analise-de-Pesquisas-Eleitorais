package sape.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Usuario implements Serializable {
    private String nome;
    private String email;
    private String senha;
    private boolean ativo;
    private List<Perfil> perfis;

    public Usuario(){
        this.perfis = new ArrayList<>();

    }

    public Usuario(String nome, String email, String senha, List<Perfil> perfis){
        this.nome = nome;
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

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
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
}


