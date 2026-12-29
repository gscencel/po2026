package pl.systemawarii.client.widok;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import pl.systemawarii.client.api.KlientHTTP;
import pl.systemawarii.client.api.KlientUzytkownikow;
import pl.systemawarii.client.api.KlientZgloszen;
import pl.systemawarii.client.nawigacja.MenedzerWidokow;
import pl.systemawarii.client.nawigacja.SesjaUzytkownika;
import pl.systemawarii.shared.StatusZgloszenia;
import pl.systemawarii.shared.Uzytkownik;
import pl.systemawarii.shared.Zgloszenie;

import java.util.List;

public class WidokPrzypisanychZadan {

    @FXML
    private Label uzytkownikLabel;

    @FXML
    private Button wylogujButton;

    @FXML
    private TableView<Zgloszenie> zadaniaTable;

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
    private Label bladLabel;

    @FXML
    private Button zmienStatusButton;

    @FXML
    private Button odswiezButton;

    private final KlientZgloszen klientZgloszen;
    private final KlientUzytkownikow klientUzytkownikow;

    public WidokPrzypisanychZadan() {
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
        int idPracownika = SesjaUzytkownika.pobierzIdUzytkownika();
        if (idPracownika <= 0) {
            bladLabel.setText("Brak zalogowanego użytkownika.");
            return;
        }

        List<Zgloszenie> zadania = klientZgloszen.pobierzZadaniaPracownika(idPracownika);
        zadaniaTable.setItems(FXCollections.observableArrayList(zadania));
    }

    @FXML
    private void obsluzZmianeStatusu() {
        bladLabel.setText("");
        Zgloszenie wybrane = zadaniaTable.getSelectionModel().getSelectedItem();
        if (wybrane == null) {
            bladLabel.setText("Wybierz zadanie z tabeli.");
            return;
        }
        if (wybrane.getStatus() == StatusZgloszenia.ODRZUCONE
                || wybrane.getStatus() == StatusZgloszenia.ZAKONCZONE) {
            bladLabel.setText("Nie można zmienić statusu zadania o statusie " + wybrane.getStatus() + ".");
            return;
        }

        MenedzerWidokow.otworzZmianeStatusu(wybrane.getId());
        odswiezListe();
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