package sape.model;

import java.io.Serializable;
import java.util.Objects;

public abstract class ParametroGlobal implements Serializable {
    private String valor;

    public ParametroGlobal() {}
    public ParametroGlobal(String valor) { this.valor = valor; }
    public String getValor() { return valor; }
    public void setValor(String valor) { this.valor = valor; }
    public abstract String getTipoParametro();

    @Override
    public String toString() { return getTipoParametro() + ": " + valor; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ParametroGlobal outro = (ParametroGlobal) obj;
        // Normaliza para comparar
        String v1 = this.valor == null ? null : this.valor.trim().toLowerCase();
        String v2 = outro.valor == null ? null : outro.valor.trim().toLowerCase();
        return Objects.equals(v1, v2);
    }

    @Override
    public int hashCode() {
        String v = this.valor == null ? null : this.valor.trim().toLowerCase();
        return Objects.hash(v);
    }
}