package pl.systemawarii.client.nawigacja;

import pl.systemawarii.shared.Uzytkownik;

public class SesjaUzytkownika {
    private static Uzytkownik zalogowanyUzytkownik;

    public static void ustawZalogowanego(Uzytkownik uzytkownik) {
        zalogowanyUzytkownik = uzytkownik;
    }

    public static Uzytkownik pobierzZalogowanego() {
        return zalogowanyUzytkownik;
    }

    public static int pobierzIdUzytkownika() {
        return zalogowanyUzytkownik != null ? zalogowanyUzytkownik.getId() : 0;
    }

    public static boolean czyZalogowany() {
        return zalogowanyUzytkownik != null;
    }

    public static void wyczysc() {
        zalogowanyUzytkownik = null;
    }
}