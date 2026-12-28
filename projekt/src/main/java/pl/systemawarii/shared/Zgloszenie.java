package pl.systemawarii.shared;

public class Zgloszenie {
    private int id;
    private String kategoria;
    private String opis;
    private String lokalizacja;
    private StatusZgloszenia status;
    private String priorytet;
    private String powodOdrzucenia;
    private int idMieszkanca;
    private int idPracownika;
    private DokumentacjaNaprawy dokumentacja;

    public Zgloszenie() {
    }

    public Zgloszenie(String kategoria, String opis, String lokalizacja, int idMieszkanca) {
        this.kategoria = kategoria;
        this.opis = opis;
        this.lokalizacja = lokalizacja;
        this.idMieszkanca = idMieszkanca;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getKategoria() {
        return kategoria;
    }

    public void setKategoria(String kategoria) {
        this.kategoria = kategoria;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public String getLokalizacja() {
        return lokalizacja;
    }

    public void setLokalizacja(String lokalizacja) {
        this.lokalizacja = lokalizacja;
    }

    public StatusZgloszenia getStatus() {
        return status;
    }

    public void setStatus(StatusZgloszenia status) {
        this.status = status;
    }

    public String getPriorytet() {
        return priorytet;
    }

    public void setPriorytet(String priorytet) {
        this.priorytet = priorytet;
    }

    public String getPowodOdrzucenia() {
        return powodOdrzucenia;
    }

    public void setPowodOdrzucenia(String powodOdrzucenia) {
        this.powodOdrzucenia = powodOdrzucenia;
    }

    public int getIdMieszkanca() {
        return idMieszkanca;
    }

    public void setIdMieszkanca(int idMieszkanca) {
        this.idMieszkanca = idMieszkanca;
    }

    public int getIdPracownika() {
        return idPracownika;
    }

    public void setIdPracownika(int idPracownika) {
        this.idPracownika = idPracownika;
    }

    public DokumentacjaNaprawy getDokumentacja() {
        return dokumentacja;
    }

    public void setDokumentacja(DokumentacjaNaprawy dokumentacja) {
        this.dokumentacja = dokumentacja;
    }
}