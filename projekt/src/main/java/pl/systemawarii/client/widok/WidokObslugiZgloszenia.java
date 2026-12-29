package pl.systemawarii.client.widok;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import pl.systemawarii.client.api.KlientHTTP;
import pl.systemawarii.client.api.KlientUzytkownikow;
import pl.systemawarii.client.api.KlientZgloszen;
import pl.systemawarii.shared.RolaUzytkownika;
import pl.systemawarii.shared.Uzytkownik;

import java.util.ArrayList;
import java.util.List;

public class WidokObslugiZgloszenia {

    @FXML
    private Label idZgloszeniaLabel;

    @FXML
    private ComboBox<String> priorytetComboBox;

    @FXML
    private ComboBox<Uzytkownik> pracownikComboBox;

    @FXML
    private Label bladLabel;

    @FXML
    private Button anulujButton;

    @FXML
    private Button zapiszButton;

    private final KlientZgloszen klientZgloszen;
    private final KlientUzytkownikow klientUzytkownikow;
    private int idZgloszenia;

    public WidokObslugiZgloszenia() {
        KlientHTTP klientHTTP = new KlientHTTP();
        this.klientZgloszen = new KlientZgloszen(klientHTTP);
        this.klientUzytkownikow = new KlientUzytkownikow(klientHTTP);
    }

    @FXML
    private void initialize() {
        priorytetComboBox.setItems(FXCollections.observableArrayList("Niski", "Średni", "Wysoki"));

        List<Uzytkownik> pracownicy = new ArrayList<>();
        for (Uzytkownik u : klientUzytkownikow.pobierzUzytkownikow()) {
            if (u.getRola() == RolaUzytkownika.PRACOWNIK_EKIPY) {
                pracownicy.add(u);
            }
        }
        pracownikComboBox.setItems(FXCollections.observableArrayList(pracownicy));

        if (pracownicy.isEmpty()) {
            bladLabel.setText("Brak pracowników ekipy w systemie. Dodaj konto w zarządzaniu użytkownikami.");
        }
    }

    public void ustawIdZgloszenia(int idZgloszenia) {
        this.idZgloszenia = idZgloszenia;
        idZgloszeniaLabel.setText("Zgłoszenie ID: " + idZgloszenia);
    }

    @FXML
    private void obsluzZapis() {
        bladLabel.setText("");

        if (idZgloszenia <= 0) {
            bladLabel.setText("Nie wskazano zgłoszenia.");
            return;
        }

        String priorytet = priorytetComboBox.getValue();
        Uzytkownik pracownik = pracownikComboBox.getValue();

        if (priorytet == null || priorytet.isBlank()) {
            bladLabel.setText("Wybierz priorytet.");
            return;
        }
        if (pracownik == null) {
            bladLabel.setText("Wybierz pracownika ekipy.");
            return;
        }

        boolean okPriorytet = klientZgloszen.ustalPriorytet(idZgloszenia, priorytet);
        boolean okPrzydzial = klientZgloszen.przydzielZadanieDoEkipy(idZgloszenia, pracownik.getId());

        if (!okPriorytet || !okPrzydzial) {
            bladLabel.setText("Nie udało się zapisać zmian (sprawdź połączenie z serwerem).");
            return;
        }

        zamknijOkno();
    }

    @FXML
    private void anuluj() {
        zamknijOkno();
    }

    private void zamknijOkno() {
        Stage stage = (Stage) anulujButton.getScene().getWindow();
        stage.close();
    }
}