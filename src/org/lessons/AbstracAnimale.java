package org.lessons;

public abstract class AbstracAnimale {
    String taglia;

    public AbstracAnimale(String taglia){
        this.taglia = taglia;
    }

    public String getTaglia() {
        return taglia;
    }

    public void setTaglia(String taglia) {
        this.taglia = taglia;
    }

    public void dormi() {
        System.out.println("Zzzzz");
    }
    public abstract void verso();

    public abstract void mangia();

}
