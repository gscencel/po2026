package pl.systemawarii.client.widok;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import pl.systemawarii.shared.StatusZgloszenia;

public class WidokZmianyStatusu {
    @FXML private Label idZgloszeniaLabel;
    @FXML private ComboBox<StatusZgloszenia> statusComboBox;
    @FXML private Label opisNaprawyLabel;
    @FXML private TextArea opisNaprawyArea;
    @FXML private Label bladLabel;
    @FXML private Button anulujButton;
    @FXML private Button zapiszButton;

    @FXML private void obsluzZapis() {}
    @FXML private void anuluj() {}

    // Metody z diagramu klas do uzupełnienia później:
    public void otworzFormularz(int idZgloszenia) {}
    public void zapiszZmianeStatusu(int idZgloszenia, StatusZgloszenia nowyStatus, String opisNaprawy) {}
}
