package pl.systemawarii.client.api;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import pl.systemawarii.shared.DokumentacjaNaprawy;
import pl.systemawarii.shared.StatusZgloszenia;
import pl.systemawarii.shared.Zgloszenie;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class KlientZgloszen {
    private final KlientHTTP klientHTTP;
    private final Gson gson;

    public KlientZgloszen(KlientHTTP klientHTTP) {
        this.klientHTTP = klientHTTP;
        this.gson = new Gson();
    }

    public int utworzZgloszenie(Zgloszenie zgloszenie) {
        if (zgloszenie == null) {
            return -1;
        }
        String odpowiedz = klientHTTP.wyslijPost("/api/zgloszenia", gson.toJson(zgloszenie));
        if (odpowiedz == null || odpowiedz.isBlank()) {
            return -1;
        }
        try {
            return Integer.parseInt(odpowiedz.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public List<Zgloszenie> pobierzWszystkieZgloszenia() {
        return parsujListeZgloszen(klientHTTP.wyslijGet("/api/zgloszenia"));
    }

    public List<Zgloszenie> pobierzZgloszeniaMieszkanca(int idMieszkanca) {
        if (idMieszkanca <= 0) {
            return new ArrayList<>();
        }
        return parsujListeZgloszen(klientHTTP.wyslijGet("/api/zgloszenia/mieszkaniec/" + idMieszkanca));
    }

    public List<Zgloszenie> pobierzZadaniaPracownika(int idPracownika) {
        if (idPracownika <= 0) {
            return new ArrayList<>();
        }
        return parsujListeZgloszen(klientHTTP.wyslijGet("/api/zgloszenia/pracownik/" + idPracownika));
    }

    public boolean odrzucZgloszenie(int idZgloszenia, String powodOdrzucenia) {
        if (idZgloszenia <= 0 || powodOdrzucenia == null || powodOdrzucenia.isBlank()) {
            return false;
        }
        Zgloszenie dane = new Zgloszenie();
        dane.setPowodOdrzucenia(powodOdrzucenia);
        String odpowiedz = klientHTTP.wyslijPut("/api/zgloszenia/" + idZgloszenia + "/odrzuc", gson.toJson(dane));
        return parsujBoolean(odpowiedz);
    }

    public boolean ustalPriorytet(int idZgloszenia, String priorytet) {
        if (idZgloszenia <= 0 || priorytet == null || priorytet.isBlank()) {
            return false;
        }
        Zgloszenie dane = new Zgloszenie();
        dane.setPriorytet(priorytet);
        String odpowiedz = klientHTTP.wyslijPut("/api/zgloszenia/" + idZgloszenia + "/priorytet", gson.toJson(dane));
        return parsujBoolean(odpowiedz);
    }

    public boolean przydzielZadanieDoEkipy(int idZgloszenia, int idPracownika) {
        if (idZgloszenia <= 0 || idPracownika <= 0) {
            return false;
        }
        Zgloszenie dane = new Zgloszenie();
        dane.setIdPracownika(idPracownika);
        String odpowiedz = klientHTTP.wyslijPut("/api/zgloszenia/" + idZgloszenia + "/przydzial", gson.toJson(dane));
        return parsujBoolean(odpowiedz);
    }

    public boolean aktualizujStatusZgloszenia(int idZgloszenia, StatusZgloszenia nowyStatus) {
        if (idZgloszenia <= 0 || nowyStatus == null) {
            return false;
        }
        Zgloszenie dane = new Zgloszenie();
        dane.setStatus(nowyStatus);
        String odpowiedz = klientHTTP.wyslijPut("/api/zgloszenia/" + idZgloszenia + "/status", gson.toJson(dane));
        return parsujBoolean(odpowiedz);
    }

    public boolean dodajDokumentacje(int idZgloszenia, DokumentacjaNaprawy dokumentacja) {
        if (idZgloszenia <= 0 || dokumentacja == null) {
            return false;
        }
        String odpowiedz = klientHTTP.wyslijPut("/api/zgloszenia/" + idZgloszenia + "/dokumentacja", gson.toJson(dokumentacja));
        return parsujBoolean(odpowiedz);
    }

    private List<Zgloszenie> parsujListeZgloszen(String odpowiedz) {
        if (odpowiedz == null || odpowiedz.isBlank()) {
            return new ArrayList<>();
        }
        try {
            Type typListy = new TypeToken<List<Zgloszenie>>() {}.getType();
            List<Zgloszenie> lista = gson.fromJson(odpowiedz, typListy);
            return lista != null ? lista : new ArrayList<>();
        } catch (JsonSyntaxException e) {
            return new ArrayList<>();
        }
    }

    private boolean parsujBoolean(String odpowiedz) {
        return odpowiedz != null && "true".equalsIgnoreCase(odpowiedz.trim());
    }
}