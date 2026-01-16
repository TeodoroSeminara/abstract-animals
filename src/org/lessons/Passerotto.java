package org.lessons;

public class Passerotto extends AbstracAnimale implements IVolante {
    String colorePiumaggio;
    String becco;

    public Passerotto(String taglia, String colorePiumaggio,String becco){
        super(taglia);
        this.colorePiumaggio = colorePiumaggio;
        this.becco = becco;

    }

    public String getColorePiumaggio() {
        return colorePiumaggio;
    }

    public void setColorePiumaggio(String colorePiumaggio) {
        this.colorePiumaggio = colorePiumaggio;
    }

    public String getBecco() {
        return becco;
    }

    public void setBecco(String becco) {
        this.becco = becco;
    }


    @Override
    public void verso(){
        System.out.println("Cip cip ciop");
    }

    @Override
    public void mangia(){
        System.out.println("Mangio insetti");
    }


    @Override
    public void vola(){
        System.out.println("Sto volando");
    }
}
