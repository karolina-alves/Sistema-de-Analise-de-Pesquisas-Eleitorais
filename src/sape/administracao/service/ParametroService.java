package sape.administracao.service;

import sape.administracao.excecoes.ParametroInvalidoException;
import sape.administracao.excecoes.PermissaoNegadaException;
import sape.administracao.persistencia.ParametroRepository;
import sape.model.ParametroGlobal;
import sape.util.Perfil;
import sape.util.SessaoAtual;

import java.util.List;

public class ParametroService {
    private ParametroRepository parametroRepository;
    private List<ParametroGlobal> parametrosSistema;

    public ParametroService(){
        this.parametroRepository = new ParametroRepository();
        this.parametrosSistema = parametroRepository.carregarParametros();
    }

    public void cadastrarParametro(ParametroGlobal parametro) throws ParametroInvalidoException, PermissaoNegadaException {
        SessaoAtual.getInstance().exigirPermissao(Perfil.ADMINISTRADOR);
        validarParametro(parametro.getValor());

        //impede duplicação de parametros do mesmo tipo
        for ( ParametroGlobal parametroG : parametrosSistema){
            if ( parametroG.getTipoParametro().equalsIgnoreCase(parametro.getTipoParametro()) && parametroG.getValor().equalsIgnoreCase(parametro.getValor().trim())){
                throw new ParametroInvalidoException("Este parâmetro ('" + parametro.getValor() + "') já está cadastrado.");
            }
        }
        parametrosSistema.add(parametro);
        parametroRepository.salvarParametros(parametrosSistema);

    }

    public void editarParametro(ParametroGlobal parametro, String valor) throws ParametroInvalidoException, PermissaoNegadaException {
        SessaoAtual.getInstance().exigirPermissao(Perfil.ADMINISTRADOR);
        validarParametro(valor);

        //verifica se editar vai causar duplicação no sistema
        for ( ParametroGlobal parametroG : parametrosSistema){
            if ( parametroG.getTipoParametro().equals(parametro.getTipoParametro()) && parametroG.getValor().equalsIgnoreCase(valor)){
                throw new ParametroInvalidoException("Já existe um parâmetro com esse nome. Escolha outro valor.");
            }
        }

        parametro.setValor(valor);
        parametroRepository.salvarParametros(parametrosSistema);
    }

    public void excluirParametro(ParametroGlobal parametro) throws ParametroInvalidoException, PermissaoNegadaException {
        SessaoAtual.getInstance().exigirPermissao(Perfil.ADMINISTRADOR);

        ParametroGlobal parametroEncontrado = null;

        for ( ParametroGlobal parametroG : parametrosSistema){
            if (parametroG.getTipoParametro().equals(parametro.getTipoParametro()) &&
                    parametroG.getValor().equalsIgnoreCase(parametro.getValor())) {

                parametroEncontrado = parametroG;
                break;
            }
        }

        if (parametroEncontrado == null){
            throw new ParametroInvalidoException("Parâmetro não encontrado para exclusão.");
        }

        parametrosSistema.remove(parametro);
        parametroRepository.salvarParametros(parametrosSistema);
    }

    public List<ParametroGlobal> listarParametros(){
        return parametrosSistema;
    }


    //METODO DE VALIDAÇÃO
    private void validarParametro(String valor) throws ParametroInvalidoException {
        if (valor == null || valor.trim().isEmpty()){
            throw new ParametroInvalidoException("O valor do parâmetro não pode estar vazio.");
        }

        if (valor.length() < 2){
            throw new ParametroInvalidoException("O valor do parâmetro deve ter pelo menos 2 caracteres.");
        }

        String valorRegex = "^[A-Za-zÀ-ÖØ-öø-ÿ0-9 \\-<>+]+$";

        if (!valor.matches(valorRegex)){
            throw new ParametroInvalidoException("O valor do parâmetro contém caracteres inválidos (use apenas letras, números, espaços, hífens ou sinais).");
        }
    }


}
