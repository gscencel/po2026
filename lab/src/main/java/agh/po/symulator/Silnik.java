package agh.po.symulator;

public class Silnik extends Komponent {
    int maxObroty;
    int obroty;

    public Silnik(int maxObr, String nazwa, int cena, int waga){
        this.maxObroty = maxObr;
        this.nazwa = nazwa;
        this.cena = cena;
        this.waga = waga;
    }



    public void uruchom(){
        obroty = 800;
    }

    public void zatrzymaj(){
        obroty = 0;
    }

    public void zwiekszObroty(){
        if (obroty < maxObroty) {
            obroty = obroty + 100;
        }
    }

    public void zmniejszObroty(){
        if (obroty > 800){
            obroty = obroty - 100;
        }
    }

    public int getObroty(){
        return obroty;
    }

}
