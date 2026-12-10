package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    int aktualnyBieg;
    int iloscBiegow;
    double aktualnePrzelozenie;
    Sprzeglo sprzeglo;

    public SkrzyniaBiegow(int liczbaBiegow, Sprzeglo s, String nazwa, int cena, int waga){
        this.iloscBiegow = liczbaBiegow;
        this.sprzeglo = s;
        this.aktualnyBieg = 0;
        this.nazwa = nazwa;
        this.cena = cena;
        this.waga = waga;
    }

    public void zwiekszBieg() throws IllegalStateException{
        if (aktualnyBieg < iloscBiegow) {
            try {
                if (sprzeglo.getStan()) {
                    aktualnyBieg += 1;
                }
            } catch (IllegalStateException e) {
                System.out.println("Nie wcisnieto sprzegla");
            }
        }
    }

    public void zmniejszBieg() throws IllegalStateException{
        if (aktualnyBieg > -1) {
            try {
                if (sprzeglo.getStan()) {
                    aktualnyBieg -= 1;
                }
            } catch (IllegalStateException e) {
                System.out.println("Nie wcisnieto sprzegla");
            }
        }
    }

    public int getAktualnyBieg(){
        return aktualnyBieg;
    }

    public double getAktualnePrzelozenie(){
        return aktualnePrzelozenie;
    }

    public Sprzeglo getSprzeglo(){
        return sprzeglo;
    }


}
