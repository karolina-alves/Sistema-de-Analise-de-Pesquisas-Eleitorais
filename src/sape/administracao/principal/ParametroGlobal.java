package sape.administracao.principal;

public abstract class ParametroGlobal {
    private int id;
    private String descricao;

    public ParametroGlobal(){}

    public ParametroGlobal(int id, String descricao){
        this.id = id;
        this.descricao = descricao;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getDescricao(){
        return "Descrição: " + descricao;
    }

    public void setDescricao(String descricao){
        this.descricao = descricao;
    }
}
