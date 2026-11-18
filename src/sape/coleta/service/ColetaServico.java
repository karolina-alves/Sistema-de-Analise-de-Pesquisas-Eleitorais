package sape.coleta.service;

import sape.model.Entrevista;
import sape.model.Participante;
import sape.model.Resposta;
import sape.model.StatusEntrevista;
import sape.pesquisas.model.Pergunta;
import sape.pesquisas.model.Pesquisa;
import sape.coleta.excecoes.*;
import sape.coleta.persistencia.ColetaRepositorio;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

public class ColetaServico {
    // No momento, o teto do estrato (o máximo) é esse,
    // porque não existe "metaMaxima no PlanoAmostral
    private static final int FATOR_TETO_ESTRATO = 2;

    private final ColetaRepositorio repositorio;
    private final List<Entrevista> bancoDeEntrevistas;

    public ColetaServico() {
        this(new ColetaRepositorio());
    }

    public ColetaServico(ColetaRepositorio repositorio) {
        this.repositorio = Objects.requireNonNull(repositorio, "Repositório não pode ser nulo.");
        List<Entrevista> carregadas = repositorio.carregar();
        this.bancoDeEntrevistas = (carregadas == null) ? new ArrayList<>() : new ArrayList<>(carregadas);
    }

    public synchronized void registrarNovaEntrevista(Entrevista novaEntrevista) {
        Objects.requireNonNull(novaEntrevista, "Entrevista não pode ser nula.");

        // Impede que uma entrevista ja finalizada de burlar o fluxo de cadastro
        if (novaEntrevista.getStatus() == StatusEntrevista.CONCLUIDA) {
            throw new IllegalArgumentException("Uma nova entrevista não pode ser registrada já como CONCLUÍDA.");
        }

        validarVinculosObrigatorios(novaEntrevista);
        validarIdUnicoNaPesquisa(novaEntrevista);
        validarPerfilParticipante(novaEntrevista.getParticipante());

        List<Entrevista> entrevistasDaPesquisa = filtrarPorPesquisa(novaEntrevista.getPesquisa());

        validarLimiteTotalPesquisa(novaEntrevista.getPesquisa(), entrevistasDaPesquisa.size());
        validarMetasAmostrais(novaEntrevista, entrevistasDaPesquisa);

        bancoDeEntrevistas.add(novaEntrevista);
        repositorio.salvar(bancoDeEntrevistas);

        Pesquisa pesquisa = novaEntrevista.getPesquisa();
        pesquisa.setQtdRealizadaEntrevistados(entrevistasDaPesquisa.size() + 1);
    }

    
    public synchronized Entrevista adicionarResposta(Entrevista entrevistaParametro, Resposta resposta) {
        Objects.requireNonNull(entrevistaParametro, "Entrevista não pode ser nula.");
        Objects.requireNonNull(resposta, "Resposta não pode ser nula.");

        Entrevista entrevistaReal = obterEntrevistaReal(entrevistaParametro);

        if (entrevistaReal.getStatus() == StatusEntrevista.CONCLUIDA) {
            throw new EntrevistaFinalizadaException("Erro (7): Uma entrevista já concluída não pode receber novas respostas.");
        }

        if (entrevistaReal.getStatus() == StatusEntrevista.CANCELADA) {
            throw new EntrevistaFinalizadaException("Erro (7): Uma entrevista já cancelada não pode receber novas respostas.");
        }

        validarRespostaPertenceAPesquisa(entrevistaReal, resposta);

        if (entrevistaReal.getRespostas() == null) {
            throw new IllegalStateException("Lista de respostas da entrevista não foi inicializada.");
        }

        boolean jaRespondida = entrevistaReal.getRespostas().stream()
                .anyMatch(r -> Objects.equals(r.getPergunta(), resposta.getPergunta()));

        if (jaRespondida) {
            throw new IllegalArgumentException("Erro (6): Esta pergunta já possui uma resposta registrada nesta entrevista.");
        }

        entrevistaReal.getRespostas().add(resposta);
        repositorio.salvar(bancoDeEntrevistas);

        return entrevistaReal; // Retorna o objeto atualizado
    }

    public synchronized Entrevista finalizarEntrevista(Entrevista entrevistaParametro) {
        Objects.requireNonNull(entrevistaParametro, "Entrevista não pode ser nula.");

        Entrevista entrevistaReal = obterEntrevistaReal(entrevistaParametro);

        if (entrevistaReal.getStatus() == StatusEntrevista.CONCLUIDA) {
            throw new EntrevistaFinalizadaException("Erro (7): Entrevista já finalizada anteriormente.");
        }

        validarPerguntasObrigatorias(entrevistaReal);

        entrevistaReal.setStatus(StatusEntrevista.CONCLUIDA);
        repositorio.salvar(bancoDeEntrevistas);

        return entrevistaReal; // Retorna o objeto atualizado
    }

    public synchronized List<Entrevista> listarTodas() {
        return Collections.unmodifiableList(new ArrayList<>(bancoDeEntrevistas));
    }

    // MÉTODOS DE VALIDAÇÃO E APOIO

    private void validarVinculosObrigatorios(Entrevista e) {
        if (e.getPesquisa() == null) {
            throw new EntrevistaSemPesquisaException("Erro (1): Toda entrevista deve estar vinculada a uma pesquisa existente.");
        }
        if (e.getParticipante() == null) {
            throw new CaracteristicaAmostraInvalidaException("Erro (5): Cada entrevista deve estar associada a um participante.");
        }
    }

    private void validarIdUnicoNaPesquisa(Entrevista nova) {
        boolean duplicada = bancoDeEntrevistas.stream().anyMatch(e ->
                Objects.equals(e.getId(), nova.getId()) &&
                        e.getPesquisa() != null &&
                        Objects.equals(e.getPesquisa().getId(), nova.getPesquisa().getId()));
        if (duplicada) {
            throw new EntrevistaDuplicadaException("Erro (2): Identificador de entrevista já registrado nesta pesquisa.");
        }
    }

    private void validarPerfilParticipante(Participante p) {
        if (p.getGenero() == null || p.getFaixaEtaria() == null || p.getEscolaridade() == null
                || p.getFaixaRenda() == null || p.getRegiao() == null) {
            throw new CaracteristicaAmostraInvalidaException(
                    "Erro (3 e 4): O participante possui um perfil incompleto. Gênero, Faixa Etária, Região, Escolaridade e Faixa de Renda são obrigatórios.");
        }
    }

    private void validarLimiteTotalPesquisa(Pesquisa pesquisa, int totalJaRealizado) {
        if (totalJaRealizado >= pesquisa.getQtdPrevistaEntrevistados()) {
            throw new LimiteAmostraExcedidoException("Erro (8): O limite de entrevistas desta pesquisa foi atingido.");
        }
    }

    private void validarMetasAmostrais(Entrevista nova, List<Entrevista> daPesquisa) {
        Pesquisa pesquisa = nova.getPesquisa();
        if (pesquisa.getPlanoAmostral() == null) return;

        int limite = pesquisa.getPlanoAmostral().getMetaMinimaPorEstrato() * FATOR_TETO_ESTRATO;
        Participante p = nova.getParticipante();

        checarEstrato(daPesquisa, Participante::getRegiao, p.getRegiao(), limite, "Região");
        checarEstrato(daPesquisa, Participante::getFaixaEtaria, p.getFaixaEtaria(), limite, "Faixa Etária");
        checarEstrato(daPesquisa, Participante::getGenero, p.getGenero(), limite, "Gênero");
        checarEstrato(daPesquisa, Participante::getEscolaridade, p.getEscolaridade(), limite, "Escolaridade");
        checarEstrato(daPesquisa, Participante::getFaixaRenda, p.getFaixaRenda(), limite, "Faixa de Renda");
    }

    private <T> void checarEstrato(List<Entrevista> entrevistas, Function<Participante, T> atributo, T valor, int limite, String nomeEstrato) {
        long total = entrevistas.stream()
                .map(Entrevista::getParticipante)
                .filter(Objects::nonNull)
                .map(atributo)
                .filter(Objects::nonNull)
                .filter(v -> v.equals(valor))
                .count();
        if (total >= limite) {
            throw new MetaAmostralAtingidaException("Erro (9): A cota de amostra para " + nomeEstrato + " deste participante já foi atingida.");
        }
    }

    private Entrevista obterEntrevistaReal(Entrevista entrevistaParametro) {
        return bancoDeEntrevistas.stream()
                .filter(e -> Objects.equals(e.getId(), entrevistaParametro.getId()) &&
                        e.getPesquisa() != null && entrevistaParametro.getPesquisa() != null &&
                        Objects.equals(e.getPesquisa().getId(), entrevistaParametro.getPesquisa().getId()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("A entrevista informada não está registrada neste serviço."));
    }

    private void validarRespostaPertenceAPesquisa(Entrevista entrevista, Resposta resposta) {
        Pesquisa pesquisa = entrevista.getPesquisa();
        if (pesquisa == null || pesquisa.getListaPerguntas() == null) return;

        if (!pesquisa.getListaPerguntas().contains(resposta.getPergunta())) {
            throw new IllegalArgumentException("A pergunta desta resposta não pertence à pesquisa da entrevista.");
        }
    }

    private void validarPerguntasObrigatorias(Entrevista entrevista) {
        Pesquisa pesquisa = entrevista.getPesquisa();
        if (pesquisa == null || pesquisa.getListaPerguntas() == null) return;

        List<Resposta> respostas = entrevista.getRespostas();
        if (respostas == null) {
            respostas = Collections.emptyList();
        }

        for (Pergunta pergunta : pesquisa.getListaPerguntas()) {
            if (!pergunta.isObrigatoria()) continue;

            final List<Resposta> respostasFinal = respostas;
            boolean respondida = respostasFinal.stream()
                    .anyMatch(r -> Objects.equals(r.getPergunta(), pergunta));

            if (!respondida) {
                throw new PerguntaObrigatoriaSemRespostaException(
                        "Erro (6): A pergunta obrigatória '" + pergunta.getEnunciado() + "' não foi respondida.");
            }
        }
    }

    private List<Entrevista> filtrarPorPesquisa(Pesquisa pesquisa) {
        List<Entrevista> resultado = new ArrayList<>();
        for (Entrevista e : bancoDeEntrevistas) {
            if (e.getPesquisa() != null && Objects.equals(e.getPesquisa().getId(), pesquisa.getId())) {
                resultado.add(e);
            }
        }
        return resultado;
    }
}