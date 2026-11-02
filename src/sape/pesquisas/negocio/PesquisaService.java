package sape.pesquisas.negocio;

import sape.pesquisas.excecoes.RegraNegocioPesquisaException;
import sape.pesquisas.model.Pesquisa;
import sape.pesquisas.model.SituacaoPesquisaEnum;
import sape.pesquisas.persistencia.PesquisaRepository;

import java.util.List;

public class PesquisaService {
    private List<Pesquisa> repositorioPesquisas;
    private PesquisaRepository pesquisaRepository;

    public PesquisaService() {
        this.pesquisaRepository = new PesquisaRepository();
        this.repositorioPesquisas = pesquisaRepository.carregarPesquisas();
    }

    public void cadastrarPesquisa(Pesquisa pesquisa) throws RegraNegocioPesquisaException {
        if (pesquisa.getId() == null || pesquisa.getId().trim().isEmpty() ||
                pesquisa.getNome() == null || pesquisa.getNome().trim().isEmpty()) {
            throw new RegraNegocioPesquisaException("RN01 Violada: Código e nome da pesquisa são obrigatórios.");
        }
        if (pesquisa.getQtdPrevistaEntrevistados() <= 0) {
            throw new RegraNegocioPesquisaException("RN01 Violada: Quantidade de entrevistados deve ser maior que zero.");
        }

        repositorioPesquisas.add(pesquisa);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public void atualizarSituacao(String idPesquisa, SituacaoPesquisaEnum novaSituacao) throws RegraNegocioPesquisaException {
        Pesquisa pesquisa = repositorioPesquisas.stream()
                .filter(p -> p.getId().equals(idPesquisa))
                .findFirst()
                .orElseThrow(() -> new RegraNegocioPesquisaException("Pesquisa não encontrada."));

        if (pesquisa.getSituacao() == SituacaoPesquisaEnum.PROCESSADA) {
            throw new RegraNegocioPesquisaException("RN08 Violada: Pesquisas com situação Processada são imutáveis.");
        }

        if (novaSituacao == SituacaoPesquisaEnum.PROCESSADA && pesquisa.getSituacao() != SituacaoPesquisaEnum.ENCERRADA) {
            throw new RegraNegocioPesquisaException("RN07 Violada: A transição para Processada exige encerramento prévio.");
        }

        pesquisa.setSituacao(novaSituacao);
        pesquisaRepository.salvarPesquisas(repositorioPesquisas);
    }

    public List<Pesquisa> listarTodas() {
        return repositorioPesquisas;
    }
}