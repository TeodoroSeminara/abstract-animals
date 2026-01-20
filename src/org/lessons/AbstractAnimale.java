package org.lessons;

public abstract class AbstractAnimale {
    private String nomeComune;
    private double peso;

    public AbstractAnimale(String nomeComune, double peso) {
        this.nomeComune = nomeComune;
        this.peso = peso;
    }

    public String getNomeComune() {
        return nomeComune;
    }

    public void setNomeComune(String nomeComune) {
        this.nomeComune = nomeComune;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void dormi() {
        System.out.println("Zzzzz");
    }

    public abstract void verso();

    public abstract void mangia();

}
