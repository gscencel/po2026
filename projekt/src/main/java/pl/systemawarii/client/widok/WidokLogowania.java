package pl.systemawarii.client.widok;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import pl.systemawarii.client.api.KlientHTTP;
import pl.systemawarii.client.api.KlientUzytkownikow;
import pl.systemawarii.client.nawigacja.MenedzerWidokow;
import pl.systemawarii.client.nawigacja.SesjaUzytkownika;
import pl.systemawarii.shared.Uzytkownik;

public class WidokLogowania {

    @FXML
    private TextField loginField;

    @FXML
    private PasswordField hasloField;

    @FXML
    private Label bladLabel;

    @FXML
    private Button zalogujButton;

    private final KlientUzytkownikow klientUzytkownikow;

    public WidokLogowania() {
        this.klientUzytkownikow = new KlientUzytkownikow(new KlientHTTP());
    }

    @FXML
    private void obsluzLogowanie() {
        bladLabel.setText("");

        String login = loginField.getText();
        String haslo = hasloField.getText();

        if (login == null || login.isBlank() || haslo == null || haslo.isBlank()) {
            bladLabel.setText("Wprowadź login i hasło.");
            return;
        }

        Uzytkownik zalogowany = klientUzytkownikow.zaloguj(login.trim(), haslo);
        if (zalogowany == null || zalogowany.getRola() == null) {
            bladLabel.setText("Nieprawidłowy login lub hasło (lub brak połączenia z serwerem).");
            return;
        }

        SesjaUzytkownika.ustawZalogowanego(zalogowany);

        switch (zalogowany.getRola()) {
            case MIESZKANIEC -> MenedzerWidokow.przelaczWidok(
                    "WidokStatusuZgloszen.fxml",
                    "Panel mieszkańca - Moje zgłoszenia"
            );
            case DYSPOZYTOR -> MenedzerWidokow.przelaczWidok(
                    "WidokListyZgloszen.fxml",
                    "Panel dyspozytora - Lista zgłoszeń"
            );
            case PRACOWNIK_EKIPY -> MenedzerWidokow.przelaczWidok(
                    "WidokPrzypisanychZadan.fxml",
                    "Panel ekipy - Przypisane zadania"
            );
        }
    }
}