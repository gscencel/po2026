package agh.po.symulator;

public class Sprzeglo extends Komponent{
    boolean stanSprzegla;

    public Sprzeglo(String nazwa, int cena, int waga){
        this.stanSprzegla = false;
        this.nazwa = nazwa;
        this.cena = cena;
        this.waga = waga;
    }

    public void wcisnij(){
        stanSprzegla = true;
    }

    public void zwolnij(){
        stanSprzegla = false;
    }

    public boolean getStan(){
        return stanSprzegla;
    }
}
