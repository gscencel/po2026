package pl.systemawarii.shared;

public class Uzytkownik {
    private int id;
    private String login;
    private String haslo;
    private RolaUzytkownika rola;

    public Uzytkownik() {
    }

    public Uzytkownik(int id, String login, String haslo, RolaUzytkownika rola) {
        this.id = id;
        this.login = login;
        this.haslo = haslo;
        this.rola = rola;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getHaslo() {
        return haslo;
    }

    public void setHaslo(String haslo) {
        this.haslo = haslo;
    }

    public RolaUzytkownika getRola() {
        return rola;
    }

    public void setRola(RolaUzytkownika rola) {
        this.rola = rola;
    }

    @Override
    public String toString() {
        return login + " (ID: " + id + ")";
    }
}