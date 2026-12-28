package pl.systemawarii.server.serwis;

import pl.systemawarii.server.repozytorium.RepozytoriumZgloszen;
import pl.systemawarii.shared.DokumentacjaNaprawy;
import pl.systemawarii.shared.StatusZgloszenia;
import pl.systemawarii.shared.Zgloszenie;

import java.util.ArrayList;
import java.util.List;

public class SerwisZgloszen {
    private final RepozytoriumZgloszen repozytorium;

    public SerwisZgloszen(RepozytoriumZgloszen repozytorium) {
        this.repozytorium = repozytorium;
    }

    public int utworzZgloszenie(Zgloszenie zgloszenie) {
        if (!walidujDane(zgloszenie)) {
            return -1;
        }

        zgloszenie.setKategoria(zgloszenie.getKategoria().trim());
        zgloszenie.setOpis(zgloszenie.getOpis().trim());
        zgloszenie.setLokalizacja(zgloszenie.getLokalizacja().trim());
        zgloszenie.setPriorytet(null);
        zgloszenie.setPowodOdrzucenia(null);
        zgloszenie.setIdPracownika(0);
        zgloszenie.setDokumentacja(null);
        nadajIdIStatus(zgloszenie);

        boolean zapisano = repozytorium.zapiszZgloszenie(zgloszenie);
        return zapisano ? zgloszenie.getId() : -1;
    }

    public List<Zgloszenie> pobierzWszystkieZgloszenia() {
        return repozytorium.pobierzWszystkieZgloszenia();
    }

    public List<Zgloszenie> pobierzZgloszeniaMieszkanca(int idMieszkanca) {
        if (idMieszkanca <= 0) {
            return new ArrayList<>();
        }
        return repozytorium.pobierzZgloszeniaUzytkownika(idMieszkanca);
    }

    public List<Zgloszenie> pobierzZadaniaPracownika(int idPracownika) {
        if (idPracownika <= 0) {
            return new ArrayList<>();
        }
        return repozytorium.pobierzZgloszeniaDlaPracownika(idPracownika);
    }

    public boolean odrzucZgloszenie(int idZgloszenia, String powodOdrzucenia) {
        if (!walidujOdrzucenie(idZgloszenia, powodOdrzucenia)) {
            return false;
        }
        return repozytorium.zapiszOdrzucenie(idZgloszenia, powodOdrzucenia.trim());
    }

    public boolean ustalPriorytet(int idZgloszenia, String priorytet) {
        if (idZgloszenia <= 0 || priorytet == null || priorytet.isBlank()) {
            return false;
        }
        Zgloszenie z = znajdzPoId(idZgloszenia);
        if (z == null || z.getStatus() == StatusZgloszenia.ODRZUCONE
                || z.getStatus() == StatusZgloszenia.ZAKONCZONE) {
            return false;
        }
        return repozytorium.zapiszPriorytet(idZgloszenia, priorytet.trim());
    }

    public boolean przydzielZadanieDoEkipy(int idZgloszenia, int idPracownika) {
        if (!walidujPrzydzial(idZgloszenia, idPracownika)) {
            return false;
        }
        return repozytorium.zapiszPrzydzialEkipy(idZgloszenia, idPracownika);
    }

    public boolean aktualizujStatusZgloszenia(int idZgloszenia, StatusZgloszenia nowyStatus) {
        if (!walidujZmianeStatusu(idZgloszenia, nowyStatus)) {
            return false;
        }
        return repozytorium.zapiszNowyStatus(idZgloszenia, nowyStatus);
    }

    public boolean dodajDokumentacje(int idZgloszenia, DokumentacjaNaprawy dokumentacja) {
        if (idZgloszenia <= 0 || !walidujDokumentacje(dokumentacja)) {
            return false;
        }
        Zgloszenie z = znajdzPoId(idZgloszenia);
        if (z == null || z.getStatus() == StatusZgloszenia.ODRZUCONE) {
            return false;
        }
        DokumentacjaNaprawy czysta = new DokumentacjaNaprawy(dokumentacja.getOpisNaprawy().trim());
        return repozytorium.zapiszDokumentacje(idZgloszenia, czysta);
    }

    private boolean walidujDane(Zgloszenie zgloszenie) {
        return zgloszenie != null
                && zgloszenie.getKategoria() != null && !zgloszenie.getKategoria().isBlank()
                && zgloszenie.getOpis() != null && !zgloszenie.getOpis().isBlank()
                && zgloszenie.getLokalizacja() != null && !zgloszenie.getLokalizacja().isBlank()
                && zgloszenie.getIdMieszkanca() > 0;
    }

    private void nadajIdIStatus(Zgloszenie zgloszenie) {
        int maxId = 0;
        for (Zgloszenie z : repozytorium.pobierzWszystkieZgloszenia()) {
            if (z.getId() > maxId) {
                maxId = z.getId();
            }
        }
        zgloszenie.setId(maxId + 1);
        zgloszenie.setStatus(StatusZgloszenia.NOWE);
    }

    private boolean walidujOdrzucenie(int idZgloszenia, String powodOdrzucenia) {
        if (idZgloszenia <= 0 || powodOdrzucenia == null || powodOdrzucenia.isBlank()) {
            return false;
        }
        Zgloszenie z = znajdzPoId(idZgloszenia);
        return z != null
                && z.getStatus() != StatusZgloszenia.ODRZUCONE
                && z.getStatus() != StatusZgloszenia.ZAKONCZONE;
    }

    private boolean walidujPrzydzial(int idZgloszenia, int idPracownika) {
        if (idZgloszenia <= 0 || idPracownika <= 0) {
            return false;
        }
        Zgloszenie z = znajdzPoId(idZgloszenia);
        return z != null
                && z.getStatus() != StatusZgloszenia.ODRZUCONE
                && z.getStatus() != StatusZgloszenia.ZAKONCZONE;
    }

    private boolean walidujZmianeStatusu(int idZgloszenia, StatusZgloszenia nowyStatus) {
        if (idZgloszenia <= 0 || nowyStatus == null || nowyStatus == StatusZgloszenia.ODRZUCONE) {
            return false;
        }
        Zgloszenie z = znajdzPoId(idZgloszenia);
        return z != null && z.getStatus() != StatusZgloszenia.ODRZUCONE;
    }

    private boolean walidujDokumentacje(DokumentacjaNaprawy dokumentacja) {
        return dokumentacja != null
                && dokumentacja.getOpisNaprawy() != null
                && !dokumentacja.getOpisNaprawy().isBlank();
    }

    private Zgloszenie znajdzPoId(int idZgloszenia) {
        for (Zgloszenie z : repozytorium.pobierzWszystkieZgloszenia()) {
            if (z.getId() == idZgloszenia) {
                return z;
            }
        }
        return null;
    }
}