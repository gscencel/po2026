package agh.po.symulator;

public class Pozycja {
    double x;
    double y;

    public Pozycja(double x, double y){
        this.x = x;
        this.y = y;
    }

    public boolean rowna(Pozycja dest){
        if ((this.x < dest.getX() + 1e-6 && dest.getX() - 1e-6 < this.x) &&(this.y < dest.getY() + 1e-6 && dest.getY() - 1e-6 < this.y)){
                return true;
        }
        else {return false;}
    }

    public void przemiesc(double dt, double v, Pozycja cel){
        if ((dt>0) && (v>0)) {
            double odleglosc = Math.sqrt(Math.pow(cel.x - this.x, 2) + Math.pow(cel.y - this.y, 2));
            double dx = v * dt * (cel.x - this.x) / odleglosc;
            double dy = v * dt * (cel.y - this.y) / odleglosc;

            if (odleglosc > (Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2)))){
                this.x += dx;
                this.y += dy;
            }
            else{
                this.x = cel.x;
                this.y = cel.y;
            }
        }
    }

    public String getPozycja(){
        String napis = "Aktualna pozycja to: " + x + ", " + y;
        return napis;
    }

    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }

    public static void main(String[] args){
        Pozycja polozenie = new Pozycja(0,0);
        Pozycja cel = new Pozycja(3,4);
        while ((polozenie.getX() != cel.getX()) && (polozenie.getY() != cel.getY())) {
            polozenie.przemiesc(0.1, 10, cel);
        }
        System.out.println(polozenie.getX());
        System.out.println(polozenie.getY());
    }
}
