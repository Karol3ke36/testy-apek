import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SzyfrTest {

    @Test
    void szyfrujCezaremJezeliWychodziPozaAlfabet() {
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem("xyz",3));
    }
    @Test
    void szyfrujCezaremJezeliKluczDodatniaWartosc() {
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem("xyz",3));
    }
    @Test
    void szyfrujCezaremJezeliKluczUjemny() {
        Assertions.assertEquals("abc", Szyfr.szyfrujCezarem("def",-3));
    }
    @Test
    void szyfrujCezaremJezeliKluczWiekszyOdDlugosciAlfabetu() {
        Assertions.assertEquals("def", Szyfr.szyfrujCezarem("xyz",29));
    }
    @Test
    void szyfrujCezaremJezeliSpacjaWekscie() {
        Assertions.assertEquals("cd ef", Szyfr.szyfrujCezarem("ab cd",2));
    }
}