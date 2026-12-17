package agh.po.symulator;

import agh.po.symulatorgui.SamochodListener;

import java.util.ArrayList;
import java.util.List;

public class Samochod extends Thread {
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;
    private String nrRejestracyjny;
    private String model;
    private double A;
    private int waga;
    private double vmax;
    private volatile Pozycja cel;

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja, String rejestr, String model, double A, int waga){
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
        this.nrRejestracyjny = rejestr;
        this.model = model;
        this.A = A;
        this.waga = waga;
        setDaemon(true);
        start();
    }

    public void wlacz(){
        silnik.uruchom();
        notifyListeners();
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
        notifyListeners();
    }

    public void wyzszyBieg() throws Exception{
            skrzynia.zwiekszBieg();
            notifyListeners();
    }

    public void nizszyBieg() throws Exception{
            skrzynia.zmniejszBieg();
            notifyListeners();
    }

    public void dodajGazu(){
        silnik.zwiekszObroty();
        notifyListeners();
    }

    public void ujmijGazu(){
        silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo(){
        skrzynia.sprzeglo.wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo(){
        skrzynia.sprzeglo.zwolnij();
        notifyListeners();
    }

    public void jedzDo(Pozycja nowyCel){
        this.cel = nowyCel;
    }


    @Override
    public void run(){
        double dt = 0.1;
        while (true){
            Pozycja docelowa = cel;
            if (docelowa != null && !pozycja.rowna(docelowa)){
                pozycja.przemiesc(dt, getVmax(), docelowa);
                notifyListeners();
            }
            try{
                Thread.sleep(100);
            } catch (InterruptedException e){
                return;
            }
        }
    }

    public String toString(){
        String napis = this.model + " / " + this.nrRejestracyjny;
        return napis;
    }

    private final List<SamochodListener> listeners = new ArrayList<>();
    public void addListener(SamochodListener l) { listeners.add(l); }
    public void removeListener(SamochodListener l) {listeners.remove(l);}
    private void notifyListeners(){
        for (SamochodListener l : listeners){
            l.update();
        }
    }

    public String getNrRejestracyjny(){
        return nrRejestracyjny;
    }

    public String getModel(){
        return model;
    }

    public double getVmax(){
        if (!skrzynia.sprzeglo.getStan()) {
            return A * skrzynia.getAktualnyBieg() * 0.2 * silnik.getObroty();
        }
        else{return 0.0;}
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

    public static void main(String[] args) throws Exception {
        Samochod car = new Samochod(new Silnik(7000, "1.8 VTEC", 1300, 100), new SkrzyniaBiegow(6, new Sprzeglo("Sachs", 650, 5), "6MT", 850, 65), new Pozycja(100, 100), "KRA12345", "Honda Civic", 0.03, 1150);
        Pozycja dest = new Pozycja(105, 105);
        car.wlacz();
        car.wcisnijSprzeglo();
        car.wyzszyBieg();
        car.zwolnijSprzeglo();
        car.jedzDo(dest);
        int t=0;
        while (t<20){
            sleep(100);
            System.out.println("X:" + car.getPozycja().getX());
            System.out.println("Y:" + car.getPozycja().getY());
            t+=1;
        }
    }}


