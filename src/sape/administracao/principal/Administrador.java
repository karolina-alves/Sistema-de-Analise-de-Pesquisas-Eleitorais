package sape.administracao.principal;

public class Administrador extends Perfil {
    private List<Usuario> listaUsuarios;
    private List<ParametroGlobal> listaParametros;

    public Administrador(){
        super("Administrador");
        this.listaUsuarios = new ArrayList<>();
        this.listaParametros = new ArrayList<>();
    }

    public List<Usuario> getListaUsuarios(){
        return listaUsuarios;
    }

    public void setListaUsuarios(List<Usuario> listaUsuarios){
        this.listaUsuarios = listaUsuarios;
    }

    public List<ParametroGlobal> getListaParametros(){
        return listaParametros;
    }

    public void setListaParametros(List<ParametroGlobal> listaParametros){
        this.listaParametros = listaParametros;
    }

}

