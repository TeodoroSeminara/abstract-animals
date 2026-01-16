package org.lessons;

public class Aquila extends AbstracAnimale implements IVolante{
    String specie;


    public Aquila(String taglia, String specie){
        super(taglia);
        this.specie = specie;
    }

    public String getSpecie() {
        return specie;
    }

    public void setSpecie(String specie) {
        this.specie = specie;
    }

    @Override
    public void verso(){
        System.out.println("kiii-eee");
    }

    @Override
    public void mangia(){
        System.out.println("Mangio pesce e altri volatili");
    }

    public void vola(){
        System.out.println("Sto volando");
    }
}
