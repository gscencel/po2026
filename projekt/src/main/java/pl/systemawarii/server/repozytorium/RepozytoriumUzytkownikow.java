package pl.systemawarii.server.repozytorium;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import pl.systemawarii.shared.Uzytkownik;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class RepozytoriumUzytkownikow {
    private final PlikJSON plikJSON;
    private final Gson gson;
    private static final Path SCIEZKA_LICZNIKA_ID = Path.of("projekt","dane", "ostatnie_id_uzytkownika.txt");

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
            uzytkownik.setId(wygenerujNastepneId(uzytkownicy));
        } else if (uzytkownik.getId() > odczytajOstatnieId()) {
            zapiszOstatnieId(uzytkownik.getId());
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
        if (idUzytkownika > odczytajOstatnieId()) {
            zapiszOstatnieId(idUzytkownika);
        }
        return zapiszListe(uzytkownicy);
    }

    private int wygenerujNastepneId(List<Uzytkownik> uzytkownicy) {
        int maxId = odczytajOstatnieId();
        for (Uzytkownik u : uzytkownicy) {
            if (u.getId() > maxId) {
                maxId = u.getId();
            }
        }
        int noweId = maxId + 1;
        zapiszOstatnieId(noweId);
        return noweId;
    }

    private int odczytajOstatnieId() {
        if (!Files.exists(SCIEZKA_LICZNIKA_ID)) {
            return 0;
        }
        try {
            String tresc = Files.readString(SCIEZKA_LICZNIKA_ID, StandardCharsets.UTF_8).trim();
            return tresc.isEmpty() ? 0 : Integer.parseInt(tresc);
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    private void zapiszOstatnieId(int id) {
        try {
            Path katalog = SCIEZKA_LICZNIKA_ID.getParent();
            if (katalog != null) {
                Files.createDirectories(katalog);
            }
            Files.writeString(SCIEZKA_LICZNIKA_ID, String.valueOf(id), StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Nie udało się zapisać licznika ID użytkowników: " + e.getMessage());
        }
    }

    private boolean zapiszListe(List<Uzytkownik> uzytkownicy) {
        String json = gson.toJson(uzytkownicy);
        return plikJSON.zapiszDane(json);
    }
}