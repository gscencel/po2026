package pl.systemawarii.client.widok;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class WidokLogowania {
    @FXML private TextField loginField;
    @FXML private PasswordField hasloField;
    @FXML private Label bladLabel;
    @FXML private Button zalogujButton;

    @FXML
    private void obsluzLogowanie() {
        String login = loginField.getText();
        String haslo = hasloField.getText();
        wprowadzDaneLogowania(login, haslo);
    }
}
