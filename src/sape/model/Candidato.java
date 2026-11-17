package sape.model;

import sape.util.Cargo;

public class Candidato extends Pessoa {
    private int numero;
    private Cargo cargo;
    private Partido partido;

    public Candidato(String nome, int numero, Cargo cargo, Partido partido) {
        super(nome);
        this.numero = numero;
        this.cargo = cargo;
        this.partido = partido;
    }

    @Override
    public String descricaoPapel() {
        return "Candidato ao cargo de " + cargo.name() + " (Número: " + numero + ") pelo partido " + partido.getSigla();
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public Cargo getCargo() { return cargo; }
    public void setCargo(Cargo cargo) { this.cargo = cargo; }

    public Partido getPartido() { return partido; }
    public void setPartido(Partido partido) { this.partido = partido; }
}