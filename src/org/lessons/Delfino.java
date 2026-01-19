package org.lessons;

public class Delfino extends AbstractAnimale implements INuotatore {
    private String colore;

    public Delfino(String nomeComune,double pesoKg, String colore) {
        super(nomeComune, pesoKg);
        this.colore = colore;
    }

    public String getColore() {
        return colore;
    }

    public void setColore(String colore) {
        this.colore = colore;
    }

    @Override
    public void verso() {
        System.out.println("click click iii");
    }

    @Override
    public void mangia() {
        System.out.println("Mangio pesci");
    }

    @Override
    public void nuota() {
        System.out.println("Sto nuotando");
    }
}
