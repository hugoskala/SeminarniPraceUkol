package hra;

public class Hra implements zpravuj {


    public static String Uvitani() {
        return "Poledne zahalila starobylý klášter do temnoty. " +
                "Vítr proniká úzkými okny a v chodbách se ozývají podivné zvuky. " +
                "Něco se probudilo pod kamennými zdmi.\n\n" +
                "Prasknutí dávné pečeti narušilo hranici mezi světem živých a mrtvých. " +
                "Z hlubin krypty se začínají zvedat dávno pohřbení.\n\n" +
                "Náhle se tichem rozezní mohutný zvon.";
    }


    @Override
    public String zpracujPrikaz(String radek) {
        if (radek == null || radek.isBlank()) {
            return "Napiš nějaký příkaz.";
        }

        String[] slova = radek.trim().split("\\s+");
        String prikaz = slova[0].toLowerCase();

        switch (prikaz) {
            case "rozhlidni":
                return "Cela je chladná a tichá. U postele stojí svíce.";

            case "prozkoumej":
                return "Co chceš prozkoumat?";

            default:
                return "Tomuto příkazu nerozumím.";
        }
    }

}














