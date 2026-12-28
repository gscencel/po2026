package pl.systemawarii.server.repozytorium;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import pl.systemawarii.shared.DokumentacjaNaprawy;
import pl.systemawarii.shared.StatusZgloszenia;
import pl.systemawarii.shared.Zgloszenie;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class RepozytoriumZgloszen {
    private final PlikJSON plikJSON;
    private final Gson gson;

    public RepozytoriumZgloszen() {
        this.plikJSON = new PlikJSON("projekt/dane/zgloszenia.json");
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public synchronized boolean zapiszZgloszenie(Zgloszenie zgloszenie) {
        List<Zgloszenie> zgloszenia = pobierzWszystkieZgloszenia();
        zgloszenia.add(zgloszenie);
        return zapiszListe(zgloszenia);
    }

    public synchronized List<Zgloszenie> pobierzWszystkieZgloszenia() {
        String json = plikJSON.odczytajDane();
        Type typListy = new TypeToken<List<Zgloszenie>>() {}.getType();
        List<Zgloszenie> lista = gson.fromJson(json, typListy);
        if (lista == null) {
            return new ArrayList<>();
        }
        return lista;
    }

    public synchronized List<Zgloszenie> pobierzZgloszeniaUzytkownika(int idMieszkanca) {
        List<Zgloszenie> wynik = new ArrayList<>();
        for (Zgloszenie z : pobierzWszystkieZgloszenia()) {
            if (z.getIdMieszkanca() == idMieszkanca) {
                wynik.add(z);
            }
        }
        return wynik;
    }

    public synchronized List<Zgloszenie> pobierzZgloszeniaDlaPracownika(int idPracownika) {
        List<Zgloszenie> wynik = new ArrayList<>();
        for (Zgloszenie z : pobierzWszystkieZgloszenia()) {
            if (z.getIdPracownika() == idPracownika) {
                wynik.add(z);
            }
        }
        return wynik;
    }

    public synchronized boolean zapiszOdrzucenie(int idZgloszenia, String powodOdrzucenia) {
        List<Zgloszenie> zgloszenia = pobierzWszystkieZgloszenia();
        Zgloszenie z = znajdzPoId(zgloszenia, idZgloszenia);
        if (z == null) {
            return false;
        }
        z.setPowodOdrzucenia(powodOdrzucenia);
        z.setStatus(StatusZgloszenia.ODRZUCONE);
        return zapiszListe(zgloszenia);
    }

    public synchronized boolean zapiszPriorytet(int idZgloszenia, String priorytet) {
        List<Zgloszenie> zgloszenia = pobierzWszystkieZgloszenia();
        Zgloszenie z = znajdzPoId(zgloszenia, idZgloszenia);
        if (z == null) {
            return false;
        }
        z.setPriorytet(priorytet);
        return zapiszListe(zgloszenia);
    }

    public synchronized boolean zapiszPrzydzialEkipy(int idZgloszenia, int idPracownika) {
        List<Zgloszenie> zgloszenia = pobierzWszystkieZgloszenia();
        Zgloszenie z = znajdzPoId(zgloszenia, idZgloszenia);
        if (z == null) {
            return false;
        }
        z.setIdPracownika(idPracownika);
        return zapiszListe(zgloszenia);
    }

    public synchronized boolean zapiszNowyStatus(int idZgloszenia, StatusZgloszenia nowyStatus) {
        List<Zgloszenie> zgloszenia = pobierzWszystkieZgloszenia();
        Zgloszenie z = znajdzPoId(zgloszenia, idZgloszenia);
        if (z == null) {
            return false;
        }
        z.setStatus(nowyStatus);
        return zapiszListe(zgloszenia);
    }

    public synchronized boolean zapiszDokumentacje(int idZgloszenia, DokumentacjaNaprawy dokumentacja) {
        List<Zgloszenie> zgloszenia = pobierzWszystkieZgloszenia();
        Zgloszenie z = znajdzPoId(zgloszenia, idZgloszenia);
        if (z == null) {
            return false;
        }
        z.setDokumentacja(dokumentacja);
        return zapiszListe(zgloszenia);
    }

    private Zgloszenie znajdzPoId(List<Zgloszenie> zgloszenia, int idZgloszenia) {
        for (Zgloszenie z : zgloszenia) {
            if (z.getId() == idZgloszenia) {
                return z;
            }
        }
        return null;
    }

    private boolean zapiszListe(List<Zgloszenie> zgloszenia) {
        String json = gson.toJson(zgloszenia);
        return plikJSON.zapiszDane(json);
    }
}