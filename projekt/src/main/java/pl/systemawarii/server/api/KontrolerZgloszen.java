package pl.systemawarii.server.api;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import pl.systemawarii.server.serwis.SerwisZgloszen;
import pl.systemawarii.shared.DokumentacjaNaprawy;
import pl.systemawarii.shared.Zgloszenie;

public class KontrolerZgloszen {
    private final SerwisZgloszen serwisZgloszen;
    private final Gson gson;

    public KontrolerZgloszen(SerwisZgloszen serwisZgloszen) {
        this.serwisZgloszen = serwisZgloszen;
        this.gson = new Gson();
    }

    public String obsluzUtworzenieZgloszenia(String zadanieJSON) {
        Zgloszenie zgloszenie = wczytajZgloszenie(zadanieJSON);
        int id = serwisZgloszen.utworzZgloszenie(zgloszenie);
        return gson.toJson(id);
    }

    public String obsluzPobranieWszystkichZgloszen() {
        return gson.toJson(serwisZgloszen.pobierzWszystkieZgloszenia());
    }

    public String obsluzPobranieZgloszenMieszkanca(int idMieszkanca) {
        return gson.toJson(serwisZgloszen.pobierzZgloszeniaMieszkanca(idMieszkanca));
    }

    public String obsluzPobranieZadanPracownika(int idPracownika) {
        return gson.toJson(serwisZgloszen.pobierzZadaniaPracownika(idPracownika));
    }

    public String obsluzOdrzucenie(int idZgloszenia, String zadanieJSON) {
        Zgloszenie dane = wczytajZgloszenie(zadanieJSON);
        if (dane == null) {
            return "false";
        }
        boolean wynik = serwisZgloszen.odrzucZgloszenie(idZgloszenia, dane.getPowodOdrzucenia());
        return gson.toJson(wynik);
    }

    public String obsluzUstaleniePriorytetu(int idZgloszenia, String zadanieJSON) {
        Zgloszenie dane = wczytajZgloszenie(zadanieJSON);
        if (dane == null) {
            return "false";
        }
        boolean wynik = serwisZgloszen.ustalPriorytet(idZgloszenia, dane.getPriorytet());
        return gson.toJson(wynik);
    }

    public String obsluzPrzydzialEkipy(int idZgloszenia, String zadanieJSON) {
        Zgloszenie dane = wczytajZgloszenie(zadanieJSON);
        if (dane == null) {
            return "false";
        }
        boolean wynik = serwisZgloszen.przydzielZadanieDoEkipy(idZgloszenia, dane.getIdPracownika());
        return gson.toJson(wynik);
    }

    public String obsluzZmianeStatusu(int idZgloszenia, String zadanieJSON) {
        Zgloszenie dane = wczytajZgloszenie(zadanieJSON);
        if (dane == null) {
            return "false";
        }
        boolean wynik = serwisZgloszen.aktualizujStatusZgloszenia(idZgloszenia, dane.getStatus());
        return gson.toJson(wynik);
    }

    public String obsluzDodanieDokumentacji(int idZgloszenia, String zadanieJSON) {
        DokumentacjaNaprawy dokumentacja = wczytajDokumentacje(zadanieJSON);
        if (dokumentacja == null) {
            return "false";
        }
        boolean wynik = serwisZgloszen.dodajDokumentacje(idZgloszenia, dokumentacja);
        return gson.toJson(wynik);
    }

    private Zgloszenie wczytajZgloszenie(String zadanieJSON) {
        if (zadanieJSON == null || zadanieJSON.isBlank()) {
            return null;
        }
        try {
            return gson.fromJson(zadanieJSON, Zgloszenie.class);
        } catch (JsonSyntaxException e) {
            return null;
        }
    }

    private DokumentacjaNaprawy wczytajDokumentacje(String zadanieJSON) {
        if (zadanieJSON == null || zadanieJSON.isBlank()) {
            return null;
        }
        try {
            return gson.fromJson(zadanieJSON, DokumentacjaNaprawy.class);
        } catch (JsonSyntaxException e) {
            return null;
        }
    }
}