package pl.systemawarii.server.repozytorium;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import pl.systemawarii.shared.Uzytkownik;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class RepozytoriumUzytkownikow {
    private final PlikJSON plikJSON;
    private final Gson gson;

    public RepozytoriumUzytkownikow() {
        this.plikJSON = new PlikJSON("projekt/dane/users.json");
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public synchronized List<Uzytkownik> pobierzUzytkownikow() {
        String json = plikJSON.odczytajDane();
        Type typListy = new TypeToken<List<Uzytkownik>>() {}.getType();
        List<Uzytkownik> lista = gson.fromJson(json, typListy);
        if (lista == null) {
            return new ArrayList<>();
        }
        return lista;
    }

    public synchronized boolean zapiszUzytkownika(Uzytkownik uzytkownik) {
        List<Uzytkownik> uzytkownicy = pobierzUzytkownikow();
        if (uzytkownik.getId() <= 0) {
            int maxId = 0;
            for (Uzytkownik u : uzytkownicy) {
                if (u.getId() > maxId) {
                    maxId = u.getId();
                }
            }
            uzytkownik.setId(maxId + 1);
        }
        uzytkownicy.add(uzytkownik);
        return zapiszListe(uzytkownicy);
    }

    public synchronized boolean usunUzytkownika(int idUzytkownika) {
        List<Uzytkownik> uzytkownicy = pobierzUzytkownikow();
        boolean usunieto = uzytkownicy.removeIf(u -> u.getId() == idUzytkownika);
        if (!usunieto) {
            return false;
        }
        return zapiszListe(uzytkownicy);
    }

    private boolean zapiszListe(List<Uzytkownik> uzytkownicy) {
        String json = gson.toJson(uzytkownicy);
        return plikJSON.zapiszDane(json);
    }
}