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

    public void zwiekszBieg() throws Exception{
        if (sprzeglo.getStan() == false) throw new Exception("Nie wciśnięto sprzęgła!");
        if (aktualnyBieg < iloscBiegow) {
                    aktualnyBieg += 1;
        }
    }

    public void zmniejszBieg() throws Exception{
        if (sprzeglo.getStan() == false) throw new Exception("Nie wciśnięto sprzęgła!");
        if (aktualnyBieg > -1) {
                    aktualnyBieg -= 1;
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
