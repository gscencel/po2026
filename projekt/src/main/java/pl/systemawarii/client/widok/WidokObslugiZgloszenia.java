package pl.systemawarii.client.widok;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import pl.systemawarii.shared.Uzytkownik;

public class WidokObslugiZgloszenia {
    @FXML private Label idZgloszeniaLabel;
    @FXML private ComboBox<String> priorytetComboBox;
    @FXML private ComboBox<Uzytkownik> pracownikComboBox;
    @FXML private Label bladLabel;
    @FXML private Button anulujButton;
    @FXML private Button zapiszButton;

    @FXML private void obsluzZapis() {}
    @FXML private void anuluj() {}

    // Metody z diagramu klas do uzupełnienia później:
    public void otworzFormularz(int idZgloszenia) {}
    public void zapiszPriorytetIPrzydzial(int idZgloszenia, String priorytet, int idPracownika) {}
}
