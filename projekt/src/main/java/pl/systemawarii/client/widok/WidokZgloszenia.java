package pl.systemawarii.client.widok;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class WidokZgloszenia {
    @FXML
    private TextField kategoriaField;
    @FXML private TextField lokalizacjaField;
    @FXML private TextArea opisArea;
    @FXML private Label bladLabel;
    @FXML private Button anulujButton;
    @FXML private Button dodajButton;

    @FXML
    private void obsluzZgloszenie() {
        bladLabel.setText("");
        String kategoria = kategoriaField.getText();
        String lokalizacja = lokalizacjaField.getText();
        String opis = opisArea.getText();
        wprowadzDaneAwarii(kategoria, opis, lokalizacja);
    }

    @FXML
    private void anuluj() {
        Stage stage = (Stage) anulujButton.getScene().getWindow();
        stage.close();
    }
}
