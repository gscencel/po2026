package agh.po.symulator;

public class Samochod {
    Silnik silnik;
    SkrzyniaBiegow skrzynia;
    Pozycja pozycja;
    String nrRejestracyjny;
    String model;
    int vmax;
    int waga;

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja, String rejestr, String model, int vmax, int waga){
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
        this.nrRejestracyjny = rejestr;
        this.model = model;
        this.vmax = vmax;
        this.waga = waga;
    }

    public void wlacz(){
        silnik.uruchom();
    }

    public void wylacz() throws Exception{
        silnik.zatrzymaj();
        if (skrzynia.aktualnyBieg == -1){
            skrzynia.zwiekszBieg();
        }
        if (skrzynia.aktualnyBieg > 0){
            while (skrzynia.aktualnyBieg > 0){
                skrzynia.zmniejszBieg();
            }
        }
    }

    public void wyzszyBieg() throws Exception{
            skrzynia.zwiekszBieg();
    }

    public void nizszyBieg() throws Exception{
            skrzynia.zmniejszBieg();
    }

    public void dodajGazu(){
        silnik.zwiekszObroty();
    }

    public void ujmijGazu(){
        silnik.zmniejszObroty();
    }

    public void wcisnijSprzeglo(){
        skrzynia.sprzeglo.wcisnij();
    }

    public void zwolnijSprzeglo(){
        skrzynia.sprzeglo.zwolnij();
    }

    public String toString(){
        String napis = this.model + " / " + this.nrRejestracyjny;
        return napis;
    }

    public String getNrRejestracyjny(){
        return nrRejestracyjny;
    }

    public String getModel(){
        return model;
    }

    public int getVmax(){
        return vmax;
    }

    public int getWaga(){ return waga; }

    public SkrzyniaBiegow getSkrzynia(){
        return skrzynia;
    }

    public Silnik getSilnik(){
        return silnik;
    }

    public Pozycja getPozycja(){
        return pozycja;
    }

}


