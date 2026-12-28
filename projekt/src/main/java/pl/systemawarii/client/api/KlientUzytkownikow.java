package pl.systemawarii.client.api;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import pl.systemawarii.shared.Uzytkownik;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class KlientUzytkownikow {
    private final KlientHTTP klientHTTP;
    private final Gson gson;

    public KlientUzytkownikow(KlientHTTP klientHTTP) {
        this.klientHTTP = klientHTTP;
        this.gson = new Gson();
    }

    public Uzytkownik zaloguj(String login, String haslo) {
        Uzytkownik dane = new Uzytkownik(0, login, haslo, null);
        String odpowiedz = klientHTTP.wyslijPost("/api/logowanie", gson.toJson(dane));
        if (odpowiedz == null || odpowiedz.isBlank() || "null".equals(odpowiedz.trim())) {
            return null;
        }
        try {
            return gson.fromJson(odpowiedz, Uzytkownik.class);
        } catch (JsonSyntaxException e) {
            return null;
        }
    }

    public void wyloguj(int idUzytkownika) {
        Uzytkownik dane = new Uzytkownik(idUzytkownika, null, null, null);
        klientHTTP.wyslijPost("/api/wylogowanie", gson.toJson(dane));
    }

    public List<Uzytkownik> pobierzUzytkownikow() {
        String odpowiedz = klientHTTP.wyslijGet("/api/uzytkownicy");
        if (odpowiedz == null || odpowiedz.isBlank()) {
            return new ArrayList<>();
        }
        try {
            Type typListy = new TypeToken<List<Uzytkownik>>() {}.getType();
            List<Uzytkownik> lista = gson.fromJson(odpowiedz, typListy);
            return lista != null ? lista : new ArrayList<>();
        } catch (JsonSyntaxException e) {
            return new ArrayList<>();
        }
    }

    public boolean dodajUzytkownika(Uzytkownik uzytkownik) {
        if (uzytkownik == null) {
            return false;
        }
        String odpowiedz = klientHTTP.wyslijPost("/api/uzytkownicy", gson.toJson(uzytkownik));
        return parsujBoolean(odpowiedz);
    }

    public boolean usunUzytkownika(int idUzytkownika) {
        if (idUzytkownika <= 0) {
            return false;
        }
        String odpowiedz = klientHTTP.wyslijDelete("/api/uzytkownicy/" + idUzytkownika);
        return parsujBoolean(odpowiedz);
    }

    private boolean parsujBoolean(String odpowiedz) {
        return odpowiedz != null && "true".equalsIgnoreCase(odpowiedz.trim());
    }
}