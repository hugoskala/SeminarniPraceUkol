package hra;

import java.util.Scanner;

public class uiText {

    public static void hraj() {
        Scanner scanner = new Scanner(System.in);
        Hra hra = new Hra();

        System.out.println(Hra.Uvitani());
        System.out.println("Nacházíš se v cele učně. Napiš 'rozhlidni' pro prohlédnutí místnosti.");

        while (true) {
            System.out.print("> ");
            String prikaz = scanner.nextLine();

            if (prikaz.equalsIgnoreCase("konec")) {
                System.out.println("Hra byla ukončena.");
                break;
            }

            String vysledek = hra.zpracujPrikaz(prikaz);
            System.out.println(vysledek);
        }

        scanner.close();
    }
}

