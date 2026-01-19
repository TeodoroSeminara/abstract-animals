package org.lessons;

public class Cane extends AbstractAnimale implements ICamminatore {
    private String nome;
    private String razza;
    private String colorePelo;

    public Cane(String nomeComune,double pesoKg, String nome, String razza, String colorePelo) {
        super(nomeComune, pesoKg);
        this.nome = nome;
        this.razza = razza;
        this.colorePelo = colorePelo;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRazza() {
        return razza;
    }

    public void setRazza(String razza) {
        this.razza = razza;
    }

    public String getColorePelo() {
        return colorePelo;
    }

    public void setColorePelo(String colorePelo) {
        this.colorePelo = colorePelo;
    }

    @Override
    public void cammina() {
        System.out.println("Mi sto muovendo");
    }

    @Override
    public void camminaPiano() {
        System.out.println("Mi sto muovendo piano");
    }

    @Override
    public void camminaVeloce() {
        System.out.println("Mi sto muovendo veloce");
    }

    @Override
    public void verso() {
        System.out.println("Bau bau micio micio");
    }

    @Override
    public void mangia() {
        System.out.println("Mangio carne");
    }
}
