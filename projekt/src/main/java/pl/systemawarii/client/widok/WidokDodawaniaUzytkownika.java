package pl.systemawarii.client.widok;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import pl.systemawarii.shared.RolaUzytkownika;

public class WidokDodawaniaUzytkownika {
    @FXML
    private TextField loginField;
    @FXML private PasswordField hasloField;
    @FXML private ComboBox<RolaUzytkownika> rolaComboBox;
    @FXML private Label bladLabel;
    @FXML private Button anulujButton;
    @FXML private Button dodajButton;

    @FXML private void obsluzDodanie() {}
    @FXML private void anuluj() {}

    // Metody z diagramu klas do uzupełnienia później:
    public void otworzFormularz() {}
    public void wprowadzDaneUzytkownika(String login, String haslo, RolaUzytkownika rola) {}
}
