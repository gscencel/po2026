package pl.systemawarii.client.widok;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pl.systemawarii.client.api.KlientHTTP;
import pl.systemawarii.client.api.KlientZgloszen;
import pl.systemawarii.client.nawigacja.SesjaUzytkownika;
import pl.systemawarii.shared.Zgloszenie;

public class WidokZgloszenia {

    @FXML
    private TextField kategoriaField;

    @FXML
    private TextField lokalizacjaField;

    @FXML
    private TextArea opisArea;

    @FXML
    private Label bladLabel;

    @FXML
    private Button anulujButton;

    @FXML
    private Button dodajButton;

    private final KlientZgloszen klientZgloszen;

    public WidokZgloszenia() {
        this.klientZgloszen = new KlientZgloszen(new KlientHTTP());
    }

    @FXML
    private void obsluzZgloszenie() {
        bladLabel.setText("");

        String kategoria = kategoriaField.getText();
        String lokalizacja = lokalizacjaField.getText();
        String opis = opisArea.getText();

        if (kategoria == null || kategoria.isBlank()
                || lokalizacja == null || lokalizacja.isBlank()
                || opis == null || opis.isBlank()) {
            bladLabel.setText("Wypełnij wszystkie pola zgłoszenia.");
            return;
        }

        int idMieszkanca = SesjaUzytkownika.pobierzIdUzytkownika();
        if (idMieszkanca <= 0) {
            bladLabel.setText("Brak zalogowanego użytkownika.");
            return;
        }

        Zgloszenie noweZgloszenie = new Zgloszenie(
                kategoria.trim(),
                opis.trim(),
                lokalizacja.trim(),
                idMieszkanca
        );

        int id = klientZgloszen.utworzZgloszenie(noweZgloszenie);
        if (id <= 0) {
            bladLabel.setText("Nie udało się zapisać zgłoszenia (sprawdź połączenie z serwerem).");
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