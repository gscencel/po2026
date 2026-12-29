package pl.systemawarii.client.widok;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextInputDialog;
import pl.systemawarii.client.api.KlientHTTP;
import pl.systemawarii.client.api.KlientUzytkownikow;
import pl.systemawarii.client.api.KlientZgloszen;
import pl.systemawarii.client.nawigacja.MenedzerWidokow;
import pl.systemawarii.client.nawigacja.SesjaUzytkownika;
import pl.systemawarii.shared.StatusZgloszenia;
import pl.systemawarii.shared.Uzytkownik;
import pl.systemawarii.shared.Zgloszenie;
import pl.systemawarii.shared.DokumentacjaNaprawy;

import java.util.List;
import java.util.Optional;

public class WidokListyZgloszen {

    @FXML
    private Label uzytkownikLabel;

    @FXML
    private Button wylogujButton;

    @FXML
    private TableView<Zgloszenie> zgloszeniaTable;

    @FXML
    private TableColumn<Zgloszenie, Integer> idColumn;

    @FXML
    private TableColumn<Zgloszenie, String> kategoriaColumn;

    @FXML
    private TableColumn<Zgloszenie, String> opisColumn;

    @FXML
    private TableColumn<Zgloszenie, String> lokalizacjaColumn;

    @FXML
    private TableColumn<Zgloszenie, StatusZgloszenia> statusColumn;

    @FXML
    private TableColumn<Zgloszenie, String> priorytetColumn;

    @FXML
    private TableColumn<Zgloszenie, Integer> idMieszkancaColumn;

    @FXML
    private TableColumn<Zgloszenie, String> idPracownikaColumn;

    @FXML
    private TableColumn<Zgloszenie, String> powodOdrzuceniaColumn;

    @FXML
    private TableColumn<Zgloszenie, String> opisNaprawyColumn;

    @FXML
    private Label bladLabel;

    @FXML
    private Button obsluzButton;

    @FXML
    private Button odrzucButton;

    @FXML
    private Button odswiezButton;

    @FXML
    private Button kontaButton;

    private final KlientZgloszen klientZgloszen;
    private final KlientUzytkownikow klientUzytkownikow;

    public WidokListyZgloszen() {
        KlientHTTP klientHTTP = new KlientHTTP();
        this.klientZgloszen = new KlientZgloszen(klientHTTP);
        this.klientUzytkownikow = new KlientUzytkownikow(klientHTTP);
    }

    @FXML
    private void initialize() {
        idColumn.setCellValueFactory(dane -> new SimpleObjectProperty<>(dane.getValue().getId()));
        kategoriaColumn.setCellValueFactory(dane -> new SimpleStringProperty(dane.getValue().getKategoria()));
        opisColumn.setCellValueFactory(dane -> new SimpleStringProperty(dane.getValue().getOpis()));
        lokalizacjaColumn.setCellValueFactory(dane -> new SimpleStringProperty(dane.getValue().getLokalizacja()));
        statusColumn.setCellValueFactory(dane -> new SimpleObjectProperty<>(dane.getValue().getStatus()));
        priorytetColumn.setCellValueFactory(dane ->
                new SimpleStringProperty(pusteJakoMyslnik(dane.getValue().getPriorytet())));
        idMieszkancaColumn.setCellValueFactory(dane ->
                new SimpleObjectProperty<>(dane.getValue().getIdMieszkanca()));
        idPracownikaColumn.setCellValueFactory(dane -> {
            int idPracownika = dane.getValue().getIdPracownika();
            String tekst = idPracownika <= 0 ? "-" : String.valueOf(idPracownika);
            return new SimpleStringProperty(tekst);
        });
        powodOdrzuceniaColumn.setCellValueFactory(dane ->
                new SimpleStringProperty(pusteJakoMyslnik(dane.getValue().getPowodOdrzucenia())));

        opisNaprawyColumn.setCellValueFactory(dane -> {
            DokumentacjaNaprawy dokumentacja = dane.getValue().getDokumentacja();
            String opisNaprawy = (dokumentacja == null) ? null : dokumentacja.getOpisNaprawy();
            return new SimpleStringProperty(pusteJakoMyslnik(opisNaprawy));
        });

        Uzytkownik zalogowany = SesjaUzytkownika.pobierzZalogowanego();
        if (zalogowany != null) {
            uzytkownikLabel.setText("Zalogowano jako: " + zalogowany.getLogin());
        } else {
            uzytkownikLabel.setText("Zalogowano jako: -");
        }

        odswiezListe();
    }

    @FXML
    private void odswiezListe() {
        bladLabel.setText("");
        List<Zgloszenie> zgloszenia = klientZgloszen.pobierzWszystkieZgloszenia();
        zgloszeniaTable.setItems(FXCollections.observableArrayList(zgloszenia));
    }

    @FXML
    private void obsluzWybraneZgloszenie() {
        bladLabel.setText("");
        Zgloszenie wybrane = zgloszeniaTable.getSelectionModel().getSelectedItem();
        if (wybrane == null) {
            bladLabel.setText("Wybierz zgłoszenie z tabeli.");
            return;
        }
        if (wybrane.getStatus() == StatusZgloszenia.ODRZUCONE
                || wybrane.getStatus() == StatusZgloszenia.ZAKONCZONE) {
            bladLabel.setText("Nie można obsługiwać zgłoszenia o statusie " + wybrane.getStatus() + ".");
            return;
        }

        MenedzerWidokow.otworzObslugeZgloszenia(wybrane.getId());
        odswiezListe();
    }

    @FXML
    private void obsluzOdrzucenie() {
        bladLabel.setText("");
        Zgloszenie wybrane = zgloszeniaTable.getSelectionModel().getSelectedItem();
        if (wybrane == null) {
            bladLabel.setText("Wybierz zgłoszenie do odrzucenia.");
            return;
        }
        if (wybrane.getStatus() == StatusZgloszenia.ODRZUCONE
                || wybrane.getStatus() == StatusZgloszenia.ZAKONCZONE) {
            bladLabel.setText("Nie można odrzucić zgłoszenia o statusie " + wybrane.getStatus() + ".");
            return;
        }

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Odrzucenie zgłoszenia");
        dialog.setHeaderText("Odrzucenie zgłoszenia ID: " + wybrane.getId());
        dialog.setContentText("Powód odrzucenia:");

        Optional<String> wynik = dialog.showAndWait();
        if (wynik.isEmpty()) {
            return;
        }

        String powod = wynik.get();
        if (powod == null || powod.isBlank()) {
            bladLabel.setText("Powód odrzucenia nie może być pusty.");
            return;
        }

        boolean odrzucono = klientZgloszen.odrzucZgloszenie(wybrane.getId(), powod.trim());
        if (!odrzucono) {
            bladLabel.setText("Nie udało się odrzucić zgłoszenia (sprawdź połączenie z serwerem).");
            return;
        }

        odswiezListe();
    }

    @FXML
    private void otworzZarzadzanieKontami() {
        MenedzerWidokow.przelaczWidok(
                "WidokZarzadzaniaKontami.fxml",
                "Panel dyspozytora - Zarządzanie użytkownikami"
        );
    }

    @FXML
    private void wyloguj() {
        int idUzytkownika = SesjaUzytkownika.pobierzIdUzytkownika();
        if (idUzytkownika > 0) {
            klientUzytkownikow.wyloguj(idUzytkownika);
        }
        SesjaUzytkownika.wyczysc();
        MenedzerWidokow.przelaczWidok(
                "WidokLogowania.fxml",
                "System Obsługi Zgłoszeń Awarii - Logowanie"
        );
    }

    private String pusteJakoMyslnik(String tekst) {
        return (tekst == null || tekst.isBlank()) ? "-" : tekst;
    }
}