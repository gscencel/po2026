package pl.systemawarii.client.widok;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import pl.systemawarii.client.api.KlientHTTP;
import pl.systemawarii.client.api.KlientZgloszen;
import pl.systemawarii.shared.DokumentacjaNaprawy;
import pl.systemawarii.shared.StatusZgloszenia;

public class WidokZmianyStatusu {

    @FXML
    private Label idZgloszeniaLabel;

    @FXML
    private ComboBox<StatusZgloszenia> statusComboBox;

    @FXML
    private Label opisNaprawyLabel;

    @FXML
    private TextArea opisNaprawyArea;

    @FXML
    private Label bladLabel;

    @FXML
    private Button anulujButton;

    @FXML
    private Button zapiszButton;

    private final KlientZgloszen klientZgloszen;
    private int idZgloszenia;

    public WidokZmianyStatusu() {
        this.klientZgloszen = new KlientZgloszen(new KlientHTTP());
    }

    @FXML
    private void initialize() {
        statusComboBox.setItems(FXCollections.observableArrayList(
                StatusZgloszenia.W_TRAKCIE,
                StatusZgloszenia.ZAKONCZONE
        ));

        statusComboBox.valueProperty().addListener((obs, staryStatus, nowyStatus) -> {
            boolean czyZakonczone = nowyStatus == StatusZgloszenia.ZAKONCZONE;
            opisNaprawyArea.setDisable(!czyZakonczone);
            if (!czyZakonczone) {
                opisNaprawyArea.clear();
            }
        });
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

        StatusZgloszenia nowyStatus = statusComboBox.getValue();
        if (nowyStatus == null) {
            bladLabel.setText("Wybierz nowy status.");
            return;
        }

        if (nowyStatus == StatusZgloszenia.ZAKONCZONE) {
            String opisNaprawy = opisNaprawyArea.getText();
            if (opisNaprawy == null || opisNaprawy.isBlank()) {
                bladLabel.setText("Dla statusu ZAKONCZONE musisz wpisać opis naprawy.");
                return;
            }

            boolean okDokumentacja = klientZgloszen.dodajDokumentacje(
                    idZgloszenia,
                    new DokumentacjaNaprawy(opisNaprawy.trim())
            );
            if (!okDokumentacja) {
                bladLabel.setText("Nie udało się zapisać dokumentacji naprawy (sprawdź połączenie z serwerem).");
                return;
            }
        }

        boolean okStatus = klientZgloszen.aktualizujStatusZgloszenia(idZgloszenia, nowyStatus);
        if (!okStatus) {
            bladLabel.setText("Nie udało się zmienić statusu (sprawdź połączenie z serwerem).");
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