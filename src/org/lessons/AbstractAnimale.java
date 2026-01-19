package org.lessons;

public abstract class AbstractAnimale {
    private String nomeComune;
    private double pesoKg;

    public AbstractAnimale(String nomeComune, double pesoKg) {
        this.nomeComune = nomeComune;
        this.pesoKg = pesoKg;
    }

    public String getNomeComune() {
        return nomeComune;
    }

    public void setNomeComune(String nomeComune) {
        this.nomeComune = nomeComune;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public void dormi() {
        System.out.println("Zzzzz");
    }

    public abstract void verso();

    public abstract void mangia();

}
