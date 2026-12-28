package pl.systemawarii.server.serwis;

import org.mindrot.jbcrypt.BCrypt;
import pl.systemawarii.server.repozytorium.RepozytoriumUzytkownikow;
import pl.systemawarii.shared.RolaUzytkownika;
import pl.systemawarii.shared.Uzytkownik;

import java.util.ArrayList;
import java.util.List;

public class SerwisUzytkownikow {
    private final RepozytoriumUzytkownikow repozytorium;

    public SerwisUzytkownikow(RepozytoriumUzytkownikow repozytorium) {
        this.repozytorium = repozytorium;
        utworzDomyslnegoDyspozytoraJesliBrak();
    }

    public Uzytkownik zaloguj(String login, String haslo) {
        if (!weryfikujDane(login, haslo)) {
            return null;
        }

        String czystyLogin = login.trim();
        for (Uzytkownik u : repozytorium.pobierzUzytkownikow()) {
            if (u.getLogin() != null && u.getLogin().equals(czystyLogin)
                    && sprawdzHaslo(haslo, u.getHaslo())) {
                return new Uzytkownik(u.getId(), u.getLogin(), null, u.getRola());
            }
        }
        return null;
    }

    public void wyloguj(int idUzytkownika) {
        if (idUzytkownika > 0) {
            System.out.println("Wylogowano użytkownika o ID: " + idUzytkownika);
        }
    }

    public List<Uzytkownik> pobierzUzytkownikow() {
        List<Uzytkownik> wynik = new ArrayList<>();
        for (Uzytkownik u : repozytorium.pobierzUzytkownikow()) {
            wynik.add(new Uzytkownik(u.getId(), u.getLogin(), null, u.getRola()));
        }
        return wynik;
    }

    public boolean dodajUzytkownika(Uzytkownik uzytkownik) {
        if (!walidujDane(uzytkownik)) {
            return false;
        }

        String zahashowane = hashujHaslo(uzytkownik.getHaslo());
        Uzytkownik nowy = new Uzytkownik(
                0,
                uzytkownik.getLogin().trim(),
                zahashowane,
                uzytkownik.getRola()
        );
        return repozytorium.zapiszUzytkownika(nowy);
    }

    public boolean usunUzytkownika(int idUzytkownika) {
        if (!walidujUsuniecie(idUzytkownika)) {
            return false;
        }
        return repozytorium.usunUzytkownika(idUzytkownika);
    }

    private boolean weryfikujDane(String login, String haslo) {
        return login != null && !login.isBlank()
                && haslo != null && !haslo.isBlank();
    }

    private String hashujHaslo(String haslo) {
        return BCrypt.hashpw(haslo, BCrypt.gensalt());
    }

    private boolean sprawdzHaslo(String haslo, String hash) {
        if (hash == null || hash.isBlank()) {
            return false;
        }
        try {
            return BCrypt.checkpw(haslo, hash);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    private boolean walidujDane(Uzytkownik uzytkownik) {
        if (uzytkownik == null) {
            return false;
        }
        if (uzytkownik.getLogin() == null || uzytkownik.getLogin().isBlank()) {
            return false;
        }
        if (uzytkownik.getHaslo() == null || uzytkownik.getHaslo().isBlank()) {
            return false;
        }
        if (uzytkownik.getRola() == null) {
            return false;
        }

        String nowyLogin = uzytkownik.getLogin().trim();
        for (Uzytkownik u : repozytorium.pobierzUzytkownikow()) {
            if (u.getLogin() != null && u.getLogin().equalsIgnoreCase(nowyLogin)) {
                return false;
            }
        }
        return true;
    }

    private boolean walidujUsuniecie(int idUzytkownika) {
        if (idUzytkownika <= 0) {
            return false;
        }

        List<Uzytkownik> uzytkownicy = repozytorium.pobierzUzytkownikow();
        Uzytkownik doUsuniecia = null;
        int liczbaDyspozytorow = 0;

        for (Uzytkownik u : uzytkownicy) {
            if (u.getId() == idUzytkownika) {
                doUsuniecia = u;
            }
            if (u.getRola() == RolaUzytkownika.DYSPOZYTOR) {
                liczbaDyspozytorow++;
            }
        }

        if (doUsuniecia == null) {
            return false;
        }
        // Zabezpieczenie przed usunięciem jedynego konta dyspozytora
        if (doUsuniecia.getRola() == RolaUzytkownika.DYSPOZYTOR && liczbaDyspozytorow <= 1) {
            return false;
        }
        return true;
    }

    private void utworzDomyslnegoDyspozytoraJesliBrak() {
        if (repozytorium.pobierzUzytkownikow().isEmpty()) {
            Uzytkownik admin = new Uzytkownik(
                    0,
                    "admin",
                    hashujHaslo("admin"),
                    RolaUzytkownika.DYSPOZYTOR
            );
            repozytorium.zapiszUzytkownika(admin);
            System.out.println("Utworzono domyślne konto dyspozytora: login 'admin', hasło 'admin'");
        }
    }
}