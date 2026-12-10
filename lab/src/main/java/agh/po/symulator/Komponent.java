package agh.po.symulator;

public abstract class Komponent {
    String nazwa;
    int waga;
    double cena;

    public String getNazwa(){
        return nazwa;
    }

    public int getWaga(){
        return waga;
    }

    public double getCena(){
        return cena;
    }
}
