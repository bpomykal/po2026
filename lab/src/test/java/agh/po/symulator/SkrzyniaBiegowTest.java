package agh.po.symulator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SkrzyniaBiegowTest {

    @Test
    public void testZmianaBieguZeSprzeglem() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Valeo", "Standard");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6-biegowa", 6, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.getAktualnyBieg());

        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktualnyBieg());

        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getAktualnyBieg());
    }

    @Test
    public void testWyjatekPrzyZmianieBieguBezSprzegla() {
        Sprzeglo sprzeglo = new Sprzeglo("Valeo", "Standard");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6-biegowa", 6, sprzeglo);


        assertThrows(Exception.class, skrzynia::zwiekszBieg);

        assertThrows(Exception.class, skrzynia::zmniejszBieg);
    }

    @Test
    public void testGraniceBiegow() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Valeo", "Standard");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "2-biegowa", 2, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktualnyBieg());

        skrzynia.zmniejszBieg();
        skrzynia.zmniejszBieg();
        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktualnyBieg());
    }
}