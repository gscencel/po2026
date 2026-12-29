package pl.systemawarii.client.widok;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pl.systemawarii.client.api.KlientHTTP;
import pl.systemawarii.client.api.KlientUzytkownikow;
import pl.systemawarii.shared.RolaUzytkownika;
import pl.systemawarii.shared.Uzytkownik;

public class WidokDodawaniaUzytkownika {

    @FXML
    private TextField loginField;

    @FXML
    private PasswordField hasloField;

    @FXML
    private ComboBox<RolaUzytkownika> rolaComboBox;

    @FXML
    private Label bladLabel;

    @FXML
    private Button anulujButton;

    @FXML
    private Button dodajButton;

    private final KlientUzytkownikow klientUzytkownikow;

    public WidokDodawaniaUzytkownika() {
        this.klientUzytkownikow = new KlientUzytkownikow(new KlientHTTP());
    }

    @FXML
    private void initialize() {
        rolaComboBox.setItems(FXCollections.observableArrayList(RolaUzytkownika.values()));
    }

    @FXML
    private void obsluzDodanie() {
        bladLabel.setText("");

        String login = loginField.getText();
        String haslo = hasloField.getText();
        RolaUzytkownika rola = rolaComboBox.getValue();

        if (login == null || login.isBlank() || haslo == null || haslo.isBlank()) {
            bladLabel.setText("Wprowadź login i hasło.");
            return;
        }
        if (rola == null) {
            bladLabel.setText("Wybierz rolę użytkownika.");
            return;
        }

        Uzytkownik nowyUzytkownik = new Uzytkownik(0, login.trim(), haslo, rola);
        boolean dodano = klientUzytkownikow.dodajUzytkownika(nowyUzytkownik);
        if (!dodano) {
            bladLabel.setText("Nie udało się dodać użytkownika (login może być zajęty lub brak połączenia z serwerem).");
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