package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    int aktualnyBieg;
    int iloscBiegow; // wszystkie biegi od 1 do n + wsteczny
    Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, Sprzeglo sprzeglo){
        super(producent, model);
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
        this.aktualnyBieg = 0;
    }

    public void zwiekszBieg() throws Exception{
        if(sprzeglo == null || !sprzeglo.stanSprzegla){
            throw new Exception("Nie mozna zwiekszyc biegu bez wcisnietego sprzegla!");
        }
        if(aktualnyBieg < iloscBiegow ){
            aktualnyBieg++;
        }
    }

    public void zmniejszBieg() throws Exception{
        if(sprzeglo == null || !sprzeglo.stanSprzegla){
            throw new Exception("Nie mozna zmniejszyc biegu bez wcisnietego sprzegla!");
        }
        if(aktualnyBieg > 0){
            aktualnyBieg--;
        }
    }

    public int getAktualnyBieg(){
        return aktualnyBieg;
    }

    public double getAktualnePrzelozenie(){
        if(aktualnyBieg == 0){
            return 0.0;
        }
        return aktualnyBieg * 0.2;
    }

    public Sprzeglo getSprzeglo(){
        return sprzeglo;
    }
}
