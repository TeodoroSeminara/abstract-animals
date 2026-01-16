package org.lessons;

public class Delfino extends AbstracAnimale implements INuotatore {
    String colore;

    public Delfino(String taglia, String colore){
        super(taglia);
        this.colore = colore;
    }

    public String getColore() {
        return colore;
    }

    public void setColore(String colore) {
        this.colore = colore;
    }

    @Override
    public void verso(){
        System.out.println("click click iii");
    }

    @Override
    public void mangia(){
        System.out.println("Mangio pesci");
    }

    @Override
    public void nuota(){
        System.out.println("Sto nuotando");
    }
}
