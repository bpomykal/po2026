package agh.po.symulator;

public class Samochod {
    Silnik silnik;
    SkrzyniaBiegow skrzynia;
    Pozycja aktualnaPozycja;

    boolean stanWlaczenia;
    String nrRejest;
    String model;
    double predkoscMax;

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja aktualnaPozycja, String nrRejest, String model, double predkoscMax){
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = aktualnaPozycja;
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.stanWlaczenia = false;
    }

    public void wlacz(){
        stanWlaczenia = true;
        silnik.uruchom();
    }

    public void wylacz(){
        stanWlaczenia = false;
        silnik.zatrzymaj();
        skrzynia.aktualnyBieg = 0;
    }

    public double getAktualnaPredkosc(){
        double A = 0.05;  // stala proporcjonlanosci
        double v = A * silnik.getObroty() * skrzynia.getAktualnePrzelozenie();
        return  Math.min(v, predkoscMax);
    }

    public void wykonajKrok(double dt, Pozycja cel){
        double v = getAktualnaPredkosc();
        aktualnaPozycja.przemiesc(dt, v, cel);
    }

    public Silnik getSilnik(){
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia(){
        return skrzynia;
    }

    public String getModel(){
        return model;
    }

    public String getNrRejest(){
        return nrRejest;
    }

    public Pozycja getPozycja(){
        return aktualnaPozycja;
    }

    public String toString() {
        return model + " (" + nrRejest + ")";
    }
}
