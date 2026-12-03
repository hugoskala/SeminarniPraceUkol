package test;

import hra.Faze;
import hra.Hra;
import hra.zpravuj;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void uvitaniObsahujeKlasterAZvon() {
        String uvitani = Hra.Uvitani();
        assertNotNull(uvitani);
        assertFalse(uvitani.isBlank());
        assertTrue(uvitani.contains("klášter"));
        assertTrue(uvitani.contains("zvon"));
    }

    @Test
    void prazdnePrikazyVratiVyzvu() {
        Hra hra = new Hra();
        String ocekavano = "Napiš nějaký příkaz.";
        assertEquals(ocekavano, hra.zpracujPrikaz(null));
        assertEquals(ocekavano, hra.zpracujPrikaz(""));
        assertEquals(ocekavano, hra.zpracujPrikaz("   "));
    }

    @Test
    void zpracovaniZnamychANeznamychPrikazu() {
        Hra hra = new Hra();
        assertEquals("Cela je chladná a tichá. U postele stojí svíce.", hra.zpracujPrikaz("rozhlidni"));
        assertEquals("Cela je chladná a tichá. U postele stojí svíce.", hra.zpracujPrikaz("  ROZHLIDNI  "));
        assertEquals("Co chceš prozkoumat?", hra.zpracujPrikaz("prozkoumej"));
        assertEquals("Co chceš prozkoumat?", hra.zpracujPrikaz("prozkoumej svici"));
        assertEquals("Tomuto příkazu nerozumím.", hra.zpracujPrikaz("neznamy"));
    }

    @Test
    void fazeHryPrechaziPostupneAZustaneNaHotovo() {
        assertEquals(Faze.FazeHry.VI_O_KLICI, Faze.FazeHry.ZACATEK.dalsi());
        assertEquals(Faze.FazeHry.MA_KLIC, Faze.FazeHry.VI_O_KLICI.dalsi());
        assertEquals(Faze.FazeHry.HOTOVO, Faze.FazeHry.MA_KLIC.dalsi());
        assertEquals(Faze.FazeHry.HOTOVO, Faze.FazeHry.HOTOVO.dalsi());
    }

    @Test
    void hraImplementujeRozhraniZpravuj() {
        Hra hra = new Hra();
        assertInstanceOf(zpravuj.class, hra);
        assertFalse(zpravuj.konecHry());
    }
}
