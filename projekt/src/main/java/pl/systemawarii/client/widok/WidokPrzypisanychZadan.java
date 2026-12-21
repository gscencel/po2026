package pl.systemawarii.client.widok;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import pl.systemawarii.shared.StatusZgloszenia;
import pl.systemawarii.shared.Zgloszenie;

public class WidokPrzypisanychZadan {
    @FXML
    private Label uzytkownikLabel;
    @FXML private TableView<Zgloszenie> zadaniaTable;
    @FXML private TableColumn<Zgloszenie, Integer> idColumn;
    @FXML private TableColumn<Zgloszenie, String> kategoriaColumn;
    @FXML private TableColumn<Zgloszenie, String> opisColumn;
    @FXML private TableColumn<Zgloszenie, String> lokalizacjaColumn;
    @FXML private TableColumn<Zgloszenie, StatusZgloszenia> statusColumn;
    @FXML private TableColumn<Zgloszenie, String> priorytetColumn;
    @FXML private Label bladLabel;
    @FXML private Button zmienStatusButton;
    @FXML private Button odswiezButton;
    @FXML private Button wylogujButton;

    @FXML private void obsluzZmianeStatusu() {}

    @FXML public void odswiezListe() {}
    @FXML public void wyloguj() {}

    // Metody z diagramu klas do uzupełnienia później:
    public void otworzPrzypisaneZadania(int idPracownika) {}
    public void otworzZmianeStatusu(int idZgloszenia) {}
}
