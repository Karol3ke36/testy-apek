import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class KalkulatorTest {

    @Test
    void suma() {
        Assertions.assertEquals(5,Kalkulator.suma(2,3));
    }
    @Test
    void testPodzielJeszczeWynikCalkowity() {
        Assertions.assertEquals(3,Kalkulator.podziel(12,4));
    }
    @Test
    void testPodzielJezeliWynikRzeczywsty() {
        Assertions.assertEquals(3,Kalkulator.podziel(10,4));
    }
    //tdd
    @Test
    void testCzyPierwszaJezeliLiczbaAniPierwszaAniZlozona(){
        Assertions.assertFalse(Kalkulator.czyPierwsza(1));
    }
    @Test
    void testCzyPierwszaJezeliLiczbaPierwszaParzysta(){
        Assertions.assertTrue(Kalkulator.czyPierwsza(2));
    }
    @Test
    void testCzyPierwszaJezeliLiczbaZlozonaParzyta(){
        Assertions.assertTrue(Kalkulator.czyPierwsza(2));
    }
}