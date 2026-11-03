package sape.estatistica.model;

public class Relatorio {
    private GraficoEnum tipoGrafico;
    private VisualizacaoEnum tipoVisualizacao;
    private DadoEnum tipoDado;
    private DadoEnum tipoDadoSecundario;

    public DadoEnum getTipoDado() {
        return tipoDado;
    }
    public void setTipoDado(DadoEnum tipoDado) {
        this.tipoDado = tipoDado;
    }

    public DadoEnum getTipoDadoSecundario() {
        return tipoDadoSecundario;
    }
    public void setTipoDadoSecundario(DadoEnum tipoDadoSecundario) {
        this.tipoDadoSecundario = tipoDadoSecundario;
    }

    public GraficoEnum getTipoGrafico() {
        return tipoGrafico;
    }
    public void setTipoGrafico(GraficoEnum tipoGrafico) {
        this.tipoGrafico = tipoGrafico;
    }

    public VisualizacaoEnum getTipoVisualizacao() {
        return tipoVisualizacao;
    }
    public void setTipoVisualizacao(VisualizacaoEnum tipoVisualizacao) {
        this.tipoVisualizacao = tipoVisualizacao;
    }

    public double CalcularPercentual(int dado, int total){
        return dado/total;
    }


}