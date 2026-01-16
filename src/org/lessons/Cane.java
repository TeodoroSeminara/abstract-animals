package org.lessons;

public class Cane extends AbstracAnimale implements ICorridore {
    String nome;
    String razza;
    String colorePelo;

    public Cane(String taglia, String nome, String razza, String colorePelo) {
        super(taglia);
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
    public void correre(){
        System.out.println("Sto correndo");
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
