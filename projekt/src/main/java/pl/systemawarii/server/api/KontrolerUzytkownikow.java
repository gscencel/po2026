package pl.systemawarii.server.api;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import pl.systemawarii.server.serwis.SerwisUzytkownikow;
import pl.systemawarii.shared.Uzytkownik;

public class KontrolerUzytkownikow {
    private final SerwisUzytkownikow serwisUzytkownikow;
    private final Gson gson;

    public KontrolerUzytkownikow(SerwisUzytkownikow serwisUzytkownikow) {
        this.serwisUzytkownikow = serwisUzytkownikow;
        this.gson = new Gson();
    }

    public String obsluzLogowanie(String zadanieJSON) {
        Uzytkownik dane = wczytajUzytkownika(zadanieJSON);
        if (dane == null) {
            return null;
        }
        Uzytkownik zalogowany = serwisUzytkownikow.zaloguj(dane.getLogin(), dane.getHaslo());
        if (zalogowany == null) {
            return null;
        }
        return gson.toJson(zalogowany);
    }

    public String obsluzWylogowanie(String zadanieJSON) {
        Uzytkownik dane = wczytajUzytkownika(zadanieJSON);
        if (dane != null) {
            serwisUzytkownikow.wyloguj(dane.getId());
        }
        return "true";
    }

    public String obsluzPobranieUzytkownikow() {
        return gson.toJson(serwisUzytkownikow.pobierzUzytkownikow());
    }

    public String obsluzDodanieUzytkownika(String zadanieJSON) {
        Uzytkownik uzytkownik = wczytajUzytkownika(zadanieJSON);
        boolean wynik = serwisUzytkownikow.dodajUzytkownika(uzytkownik);
        return gson.toJson(wynik);
    }

    public String obsluzUsuniecieUzytkownika(int idUzytkownika) {
        boolean wynik = serwisUzytkownikow.usunUzytkownika(idUzytkownika);
        return gson.toJson(wynik);
    }

    private Uzytkownik wczytajUzytkownika(String zadanieJSON) {
        if (zadanieJSON == null || zadanieJSON.isBlank()) {
            return null;
        }
        try {
            return gson.fromJson(zadanieJSON, Uzytkownik.class);
        } catch (JsonSyntaxException e) {
            return null;
        }
    }
}