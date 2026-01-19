package org.lessons;

public class Aquila extends AbstractAnimale implements IVolante {
    private String specie;


    public Aquila(String nomeComune,double pesoKg, String specie) {
        super(nomeComune, pesoKg);
        this.specie = specie;
    }

    public String getSpecie() {
        return specie;
    }

    public void setSpecie(String specie) {
        this.specie = specie;
    }

    @Override
    public void verso() {
        System.out.println("kiii-eee");
    }

    @Override
    public void mangia() {
        System.out.println("Mangio pesce e altri volatili");
    }

    @Override
    public void vola() {
        System.out.println("Sto volando");
    }
}
