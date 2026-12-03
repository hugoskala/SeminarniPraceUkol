package test;

import hra.Faze;
import hra.Hra;
import hra.zpravuj;

import java.util.Objects;

/**
 * Základní testy pro hru bez externích knihoven.
 */
public class MainTest {

    private static int projiteTesty = 0;

    public static void main(String[] args) {
        testUvitani();
        testPrazdnePrikazy();
        testZpracovaniPrikazu();
        testFazeHry();
        testRozhraniZpravuj();

        System.out.println("Všechny testy prošly (" + projiteTesty + ").");
    }

    private static void testUvitani() {
        String uvitani = Hra.Uvitani();
        overPravda(uvitani != null && !uvitani.isBlank(), "Uvitani nesmí být prázdné");
        overPravda(uvitani.contains("klášter"), "Uvitani má zmiňovat klášter");
        overPravda(uvitani.contains("zvon"), "Uvitani má zmiňovat zvon");
    }

    private static void testPrazdnePrikazy() {
        Hra hra = new Hra();
        String ocekavano = "Napiš nějaký příkaz.";
        overStejne(ocekavano, hra.zpracujPrikaz(null), "null příkaz");
        overStejne(ocekavano, hra.zpracujPrikaz(""), "prázdný příkaz");
        overStejne(ocekavano, hra.zpracujPrikaz("   "), "samé mezery");
    }

    private static void testZpracovaniPrikazu() {
        Hra hra = new Hra();
        overStejne(
                "Cela je chladná a tichá. U postele stojí svíce.",
                hra.zpracujPrikaz("rozhlidni"),
                "příkaz rozhlidni"
        );
        overStejne(
                "Cela je chladná a tichá. U postele stojí svíce.",
                hra.zpracujPrikaz("  ROZHLIDNI  "),
                "příkaz ROZHLIDNI s mezerami a velkými písmeny"
        );
        overStejne(
                "Co chceš prozkoumat?",
                hra.zpracujPrikaz("prozkoumej"),
                "příkaz prozkoumej"
        );
        overStejne(
                "Co chceš prozkoumat?",
                hra.zpracujPrikaz("prozkoumej svici"),
                "příkaz prozkoumej s argumentem"
        );
        overStejne(
                "Tomuto příkazu nerozumím.",
                hra.zpracujPrikaz("neznamy"),
                "neznámý příkaz"
        );
    }

    private static void testFazeHry() {
        overStejne(Faze.FazeHry.VI_O_KLICI, Faze.FazeHry.ZACATEK.dalsi(), "ZACATEK -> VI_O_KLICI");
        overStejne(Faze.FazeHry.MA_KLIC, Faze.FazeHry.VI_O_KLICI.dalsi(), "VI_O_KLICI -> MA_KLIC");
        overStejne(Faze.FazeHry.HOTOVO, Faze.FazeHry.MA_KLIC.dalsi(), "MA_KLIC -> HOTOVO");
        overStejne(Faze.FazeHry.HOTOVO, Faze.FazeHry.HOTOVO.dalsi(), "HOTOVO zůstane HOTOVO");
    }

    private static void testRozhraniZpravuj() {
        Hra hra = new Hra();
        overPravda(hra instanceof zpravuj, "Hra implementuje rozhraní zpravuj");
        overPravda(!zpravuj.konecHry(), "Výchozí konecHry() vrací false");
    }

    private static void overStejne(Object ocekavano, Object skutecnost, String nazevTestu) {
        if (!Objects.equals(ocekavano, skutecnost)) {
            throw new AssertionError(
                    "Test selhal [" + nazevTestu + "]: očekáváno <" + ocekavano + ">, ale bylo <" + skutecnost + ">"
            );
        }
        projiteTesty++;
    }

    private static void overPravda(boolean podminka, String nazevTestu) {
        if (!podminka) {
            throw new AssertionError("Test selhal [" + nazevTestu + "]");
        }
        projiteTesty++;
    }
}
