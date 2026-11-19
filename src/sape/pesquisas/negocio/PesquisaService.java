package sape.pesquisas.negocio;

import sape.administracao.persistencia.CandidatosPartidosRepository;
import sape.administracao.persistencia.ParametroRepository;
import sape.model.Candidato;
import sape.model.ParametroGlobal;
import sape.model.Regiao;
import sape.pesquisas.excecoes.RegraNegocioPesquisaException;
import sape.pesquisas.model.*;
import sape.pesquisas.persistencia.PesquisaRepository;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PesquisaService {
    private List<Pesquisa> repositorioPesquisas;
    private PesquisaRepository pesquisaRepository;
    private ParametroRepository parametroRepository;
    private CandidatosPartidosRepository candidatosRepository;

    public PesquisaService() {
        this.pesquisaRepository = new PesquisaRepository();
        this.parametroRepository = new ParametroRepository();
        this.candidatosRepository = new CandidatosPartidosRepository();
        this.repositorioPesquisas = pesquisaRepository.carregarPesquisas();
    }

    public void cadastrarPesquisa(Pesquisa pesquisa) throws RegraNegocioPesquisaException {
        validarDadosPesquisa(pesquisa, true);
        repositorioPesquisas.add(pesquisa);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void editarPesquisa(String idOriginal, Pesquisa dadosAtualizados) throws RegraNegocioPesquisaException {
        Pesquisa existente = buscarPorId(idOriginal);
        verificarMutabilidade(existente);
        validarDadosPesquisa(dadosAtualizados, false);

        existente.setNome(dadosAtualizados.getNome());
        existente.setDataInicio(dadosAtualizados.getDataInicio());
        existente.setDataFim(dadosAtualizados.getDataFim());
        existente.setQtdPrevistaEntrevistados(dadosAtualizados.getQtdPrevistaEntrevistados());
        existente.setCargo(dadosAtualizados.getCargo());
        existente.setTipoPesquisa(dadosAtualizados.getTipoPesquisa());
        existente.setPlanoAmostral(dadosAtualizados.getPlanoAmostral());

        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void excluirPesquisa(String idPesquisa) throws RegraNegocioPesquisaException {
        Pesquisa existente = buscarPorId(idPesquisa);
        verificarMutabilidade(existente);
        repositorioPesquisas.remove(existente);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void atualizarSituacao(String idPesquisa, SituacaoPesquisaEnum novaSituacao) throws RegraNegocioPesquisaException {
        Pesquisa pesquisa = buscarPorId(idPesquisa);
        verificarMutabilidade(pesquisa);

        if (novaSituacao == SituacaoPesquisaEnum.EM_COLETA) {
            if (pesquisa.getListaPerguntas().isEmpty()) {
                throw new RegraNegocioPesquisaException("Adicione ao menos uma pergunta ao questionário antes de iniciar a coleta.");
            }
            if ((pesquisa.getTipoPesquisa() == TipoPesquisaEnum.INTENCAO_VOTO ||
                    pesquisa.getTipoPesquisa() == TipoPesquisaEnum.SEGUNDO_TURNO_SIMULADO) &&
                    pesquisa.getListaCandidatos().size() < 2) {
                throw new RegraNegocioPesquisaException("RN02 Violada: Pesquisas de intenção de voto ou 2º turno exigem no mínimo 2 candidatos vinculados.");
            }
        }

        if (novaSituacao == SituacaoPesquisaEnum.PROCESSADA && pesquisa.getSituacao() != SituacaoPesquisaEnum.ENCERRADA) {
            throw new RegraNegocioPesquisaException("RN07 Violada: A transição para Processada exige encerramento prévio.");
        }

        pesquisa.setSituacao(novaSituacao);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void adicionarPergunta(String idPesquisa, Pergunta pergunta) throws RegraNegocioPesquisaException {
        Pesquisa pesquisa = buscarPorId(idPesquisa);
        verificarMutabilidade(pesquisa);

        if (pergunta.getEnunciado() == null || pergunta.getEnunciado().trim().isEmpty()) {
            throw new RegraNegocioPesquisaException("O enunciado da pergunta é obrigatório.");
        }

        pesquisa.adicionarPergunta(pergunta);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void removerPergunta(String idPesquisa, Pergunta pergunta) throws RegraNegocioPesquisaException {
        Pesquisa pesquisa = buscarPorId(idPesquisa);
        verificarMutabilidade(pesquisa);
        pesquisa.removerPergunta(pergunta);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void adicionarOpcaoAPergunta(String idPesquisa, Pergunta pergunta, OpcaoResposta opcao) throws RegraNegocioPesquisaException {
        Pesquisa pesquisa = buscarPorId(idPesquisa);
        verificarMutabilidade(pesquisa);

        if (opcao.getTexto() == null || opcao.getTexto().trim().isEmpty()) {
            throw new RegraNegocioPesquisaException("O texto da opção de resposta é obrigatório.");
        }

        pergunta.adicionarOpcao(opcao);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void removerOpcaoDePergunta(String idPesquisa, Pergunta pergunta, OpcaoResposta opcao) throws RegraNegocioPesquisaException {
        Pesquisa pesquisa = buscarPorId(idPesquisa);
        verificarMutabilidade(pesquisa);
        pergunta.removerOpcao(opcao);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void associarRegiao(String idPesquisa, Regiao regiao) throws RegraNegocioPesquisaException {
        Pesquisa pesquisa = buscarPorId(idPesquisa);
        verificarMutabilidade(pesquisa);

        if (regiao == null) {
            throw new RegraNegocioPesquisaException("Selecione uma região válida.");
        }

        boolean jaExiste = pesquisa.getListaRegioes().stream()
                .anyMatch(r -> r.getValor().equalsIgnoreCase(regiao.getValor()));
        if (jaExiste) {
            throw new RegraNegocioPesquisaException("Esta região já está vinculada à pesquisa.");
        }

        pesquisa.associarRegiao(regiao);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void removerRegiao(String idPesquisa, Regiao regiao) throws RegraNegocioPesquisaException {
        Pesquisa pesquisa = buscarPorId(idPesquisa);
        verificarMutabilidade(pesquisa);
        pesquisa.removerRegiao(regiao);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void associarCandidato(String idPesquisa, Candidato candidato) throws RegraNegocioPesquisaException {
        Pesquisa pesquisa = buscarPorId(idPesquisa);
        verificarMutabilidade(pesquisa);

        if (candidato == null) {
            throw new RegraNegocioPesquisaException("Selecione um candidato válido.");
        }

        // RN03: Compatibilidade de cargo entre CargoEnum (Pesquisa) e Cargo (Candidato)
        if (!cargosCompativeis(pesquisa.getCargo(), candidato.getCargo())) {
            throw new RegraNegocioPesquisaException("RN03 Violada: O candidato disputa " + candidato.getCargo() +
                    ", mas a pesquisa é para " + pesquisa.getCargo() + ".");
        }

        // RN05: Unicidade do candidato
        boolean duplicado = pesquisa.getListaCandidatos().stream()
                .anyMatch(c -> c.getNumero() == candidato.getNumero() && c.getCargo() == candidato.getCargo());
        if (duplicado) {
            throw new RegraNegocioPesquisaException("RN05 Violada: O candidato " + candidato.getNome() + " já está vinculado a esta pesquisa.");
        }

        pesquisa.associarCandidato(candidato);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void removerCandidato(String idPesquisa, Candidato candidato) throws RegraNegocioPesquisaException {
        Pesquisa pesquisa = buscarPorId(idPesquisa);
        verificarMutabilidade(pesquisa);
        pesquisa.removerCandidato(candidato);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void registrarEntrevistasRealizadas(String idPesquisa, int quantidadeAdicional) throws RegraNegocioPesquisaException {
        Pesquisa pesquisa = buscarPorId(idPesquisa);

        if (pesquisa.getSituacao() != SituacaoPesquisaEnum.EM_COLETA) {
            throw new RegraNegocioPesquisaException("RN06 Violada: Só é permitido registrar entrevistas quando a pesquisa está EM_COLETA.");
        }
        if (quantidadeAdicional <= 0) {
            throw new RegraNegocioPesquisaException("Informe uma quantidade positiva de entrevistas realizadas.");
        }

        pesquisa.setQtdRealizadaEntrevistados(pesquisa.getQtdRealizadaEntrevistados() + quantidadeAdicional);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public List<Pesquisa> filtrarPesquisas(String texto, CargoEnum cargo, TipoPesquisaEnum tipo, SituacaoPesquisaEnum situacao) {
        return repositorioPesquisas.stream().filter(p -> {
            boolean bateTexto = (texto == null || texto.trim().isEmpty() ||
                    p.getNome().toLowerCase().contains(texto.trim().toLowerCase()) ||
                    p.getId().toLowerCase().contains(texto.trim().toLowerCase()));
            boolean bateCargo = (cargo == null || p.getCargo() == cargo);
            boolean bateTipo = (tipo == null || p.getTipoPesquisa() == tipo);
            boolean bateSituacao = (situacao == null || p.getSituacao() == situacao);
            return bateTexto && bateCargo && bateTipo && bateSituacao;
        }).collect(Collectors.toList());
    }

    public List<Regiao> listarRegioesCadastradas() {
        List<Regiao> regioes = new ArrayList<>();
        for (ParametroGlobal param : parametroRepository.carregarParametros()) {
            if (param instanceof Regiao) {
                regioes.add((Regiao) param);
            }
        }
        return regioes;
    }

    public List<Candidato> listarCandidatosCadastrados() {
        return candidatosRepository.carregarCandidatos();
    }

    public List<Pesquisa> listarTodas() {
        return repositorioPesquisas;
    }

    private boolean cargosCompativeis(CargoEnum cargoPesquisa, sape.util.Cargo cargoCandidato) {
        if (cargoPesquisa == null || cargoCandidato == null) return false;
        if (cargoPesquisa.name().equals(cargoCandidato.name())) return true;
        return cargoPesquisa == CargoEnum.DEPUTADO_ESTADUAL && cargoCandidato == sape.util.Cargo.DEPUTADO_DISTRITAL;
    }

    private Pesquisa buscarPorId(String idPesquisa) throws RegraNegocioPesquisaException {
        return repositorioPesquisas.stream()
                .filter(p -> p.getId().equals(idPesquisa))
                .findFirst()
                .orElseThrow(() -> new RegraNegocioPesquisaException("Pesquisa não encontrada."));
    }

    private void verificarMutabilidade(Pesquisa pesquisa) throws RegraNegocioPesquisaException {
        if (pesquisa.getSituacao() == SituacaoPesquisaEnum.PROCESSADA) {
            throw new RegraNegocioPesquisaException("RN08 Violada: Pesquisas com situação Processada são imutáveis.");
        }
    }

    private void validarDadosPesquisa(Pesquisa pesquisa, boolean verificarIdDuplicado) throws RegraNegocioPesquisaException {
        if (pesquisa.getId() == null || pesquisa.getId().trim().isEmpty() ||
                pesquisa.getNome() == null || pesquisa.getNome().trim().isEmpty()) {
            throw new RegraNegocioPesquisaException("RN01 Violada: Código e nome da pesquisa são obrigatórios.");
        }
        if (verificarIdDuplicado) {
            boolean existe = repositorioPesquisas.stream().anyMatch(p -> p.getId().equalsIgnoreCase(pesquisa.getId().trim()));
            if (existe) {
                throw new RegraNegocioPesquisaException("RN01 Violada: Já existe uma pesquisa com o código '" + pesquisa.getId() + "'.");
            }
        }
        if (pesquisa.getCargo() == null || pesquisa.getTipoPesquisa() == null) {
            throw new RegraNegocioPesquisaException("RN01 Violada: Selecione o cargo e o tipo da pesquisa.");
        }
        if (pesquisa.getDataInicio() == null || pesquisa.getDataInicio().isEmpty() ||
                pesquisa.getDataFim() == null || pesquisa.getDataFim().isEmpty()) {
            throw new RegraNegocioPesquisaException("RN01 Violada: Informe as datas de início e fim da coleta.");
        }
        try {
            LocalDate inicio = LocalDate.parse(pesquisa.getDataInicio());
            LocalDate fim = LocalDate.parse(pesquisa.getDataFim());
            if (fim.isBefore(inicio)) {
                throw new RegraNegocioPesquisaException("RN01 Violada: A data final deve ser maior ou igual à data inicial.");
            }
        } catch (DateTimeParseException ignored) {}
        if (pesquisa.getQtdPrevistaEntrevistados() <= 0) {
            throw new RegraNegocioPesquisaException("RN01 Violada: A amostra prevista deve ser maior que zero.");
        }
    }
}