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

public class WidokStatusuZgloszen {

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
    private TableColumn<Zgloszenie, String> powodOdrzuceniaColumn;

    @FXML
    private Label bladLabel;

    @FXML
    private Button noweZgloszenieButton;

    @FXML
    private Button odswiezButton;

    private final KlientZgloszen klientZgloszen;
    private final KlientUzytkownikow klientUzytkownikow;

    public WidokStatusuZgloszen() {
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
        powodOdrzuceniaColumn.setCellValueFactory(dane ->
                new SimpleStringProperty(pusteJakoMyslnik(dane.getValue().getPowodOdrzucenia())));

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
        int idMieszkanca = SesjaUzytkownika.pobierzIdUzytkownika();
        if (idMieszkanca <= 0) {
            bladLabel.setText("Brak zalogowanego użytkownika.");
            return;
        }

        List<Zgloszenie> zgloszenia = klientZgloszen.pobierzZgloszeniaMieszkanca(idMieszkanca);
        zgloszeniaTable.setItems(FXCollections.observableArrayList(zgloszenia));
    }

    @FXML
    private void otworzNoweZgloszenie() {
        bladLabel.setText("");
        MenedzerWidokow.otworzOknoModalne("WidokZgloszenia.fxml", "Nowe zgłoszenie awarii");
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