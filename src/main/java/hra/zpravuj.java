package hra;

public interface zpravuj {
    String zpracujPrikaz(String radek);

    static boolean konecHry() {
        return false;
    }
}

