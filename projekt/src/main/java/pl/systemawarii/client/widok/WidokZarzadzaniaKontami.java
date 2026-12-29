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
import pl.systemawarii.client.nawigacja.MenedzerWidokow;
import pl.systemawarii.client.nawigacja.SesjaUzytkownika;
import pl.systemawarii.shared.RolaUzytkownika;
import pl.systemawarii.shared.Uzytkownik;

import java.util.List;

public class WidokZarzadzaniaKontami {

    @FXML
    private Button wrocButton;

    @FXML
    private TableView<Uzytkownik> uzytkownicyTable;

    @FXML
    private TableColumn<Uzytkownik, Integer> idColumn;

    @FXML
    private TableColumn<Uzytkownik, String> loginColumn;

    @FXML
    private TableColumn<Uzytkownik, RolaUzytkownika> rolaColumn;

    @FXML
    private Label bladLabel;

    @FXML
    private Button dodajButton;

    @FXML
    private Button usunButton;

    @FXML
    private Button odswiezButton;

    private final KlientUzytkownikow klientUzytkownikow;

    public WidokZarzadzaniaKontami() {
        this.klientUzytkownikow = new KlientUzytkownikow(new KlientHTTP());
    }

    @FXML
    private void initialize() {
        idColumn.setCellValueFactory(dane -> new SimpleObjectProperty<>(dane.getValue().getId()));
        loginColumn.setCellValueFactory(dane -> new SimpleStringProperty(dane.getValue().getLogin()));
        rolaColumn.setCellValueFactory(dane -> new SimpleObjectProperty<>(dane.getValue().getRola()));

        odswiezListe();
    }

    @FXML
    private void odswiezListe() {
        bladLabel.setText("");
        List<Uzytkownik> uzytkownicy = klientUzytkownikow.pobierzUzytkownikow();
        uzytkownicyTable.setItems(FXCollections.observableArrayList(uzytkownicy));
    }

    @FXML
    private void otworzDodawanieUzytkownika() {
        bladLabel.setText("");
        MenedzerWidokow.otworzOknoModalne("WidokDodawaniaUzytkownika.fxml", "Dodawanie użytkownika");
        odswiezListe();
    }

    @FXML
    private void obsluzUsuniecie() {
        bladLabel.setText("");
        Uzytkownik wybrany = uzytkownicyTable.getSelectionModel().getSelectedItem();
        if (wybrany == null) {
            bladLabel.setText("Wybierz użytkownika do usunięcia.");
            return;
        }
        if (wybrany.getId() == SesjaUzytkownika.pobierzIdUzytkownika()) {
            bladLabel.setText("Nie możesz usunąć aktualnie zalogowanego konta.");
            return;
        }

        boolean usunieto = klientUzytkownikow.usunUzytkownika(wybrany.getId());
        if (!usunieto) {
            bladLabel.setText("Nie udało się usunąć użytkownika (może to być ostatni dyspozytor lub błąd połączenia).");
            return;
        }

        odswiezListe();
    }

    @FXML
    private void wrocDoListyZgloszen() {
        MenedzerWidokow.przelaczWidok(
                "WidokListyZgloszen.fxml",
                "Panel dyspozytora - Lista zgłoszeń"
        );
    }
}