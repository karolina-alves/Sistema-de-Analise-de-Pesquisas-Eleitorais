package sape.administracao.principal;

public abstract class Perfil {
    private String tipoPerfil;

    public Perfil(String tipoPerfil){
            this.tipoPerfil = tipoPerfil;
    }

    public String getTipoPerfil(){
        return tipoPerfil;
    }
    public void setTipoPerfil(String tipoPerfil){
        this.tipoPerfil = tipoPerfil;
    }
    }