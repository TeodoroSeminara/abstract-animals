package org.lessons;

public class Main {
    public static void main(String[] args) {

        Cane cane = new Cane("Nico", "Grande", "Pitbull", "Nero e bianco");
        Passerotto passerotto = new Passerotto("Piccola", "marrone", "piccolo");
        Delfino delfino = new Delfino("Grande", "blu");
        Aquila aquila = new Aquila("Media", "reale");

        System.out.println("Cane");
        cane.dormi();
        cane.verso();
        cane.mangia();
        cane.correre();
        faiCorrere(cane);

        System.out.println("Delfino");
        delfino.dormi();
        delfino.verso();
        delfino.mangia();
        delfino.nuota();
        faiNuotare(delfino);

        System.out.println("Passerotto");
        passerotto.dormi();
        passerotto.verso();
        passerotto.mangia();
        passerotto.vola();
        faiVolare(passerotto);

        System.out.println("Aquila");
        aquila.dormi();
        aquila.mangia();
        aquila.verso();
        aquila.vola();
        faiVolare(aquila);

    }

    public static void faiVolare(IVolante animale) {
        animale.vola();
    }

    public static void faiNuotare(INuotatore animale) {
        animale.nuota();
    }

    public static void faiCorrere(ICorridore animale) {
        animale.correre();
    }
}

