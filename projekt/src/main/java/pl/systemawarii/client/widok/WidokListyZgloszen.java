package pl.systemawarii.client.widok;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import pl.systemawarii.shared.StatusZgloszenia;
import pl.systemawarii.shared.Zgloszenie;

public class WidokListyZgloszen {
    @FXML private TableView<Zgloszenie> zgloszeniaTable;
    @FXML private TableColumn<Zgloszenie, Integer> idColumn;
    @FXML private TableColumn<Zgloszenie, String> kategoriaColumn;
    @FXML private TableColumn<Zgloszenie, String> opisColumn;
    @FXML private TableColumn<Zgloszenie, String> lokalizacjaColumn;
    @FXML private TableColumn<Zgloszenie, StatusZgloszenia> statusColumn;
    @FXML private TableColumn<Zgloszenie, String> priorytetColumn;
    @FXML private TableColumn<Zgloszenie, Integer> idMieszkancaColumn;
    @FXML private TableColumn<Zgloszenie, Integer> idPracownikaColumn;
    @FXML private TableColumn<Zgloszenie, String> powodOdrzuceniaColumn;
    @FXML private Label uzytkownikLabel;
    @FXML private Label bladLabel;
    @FXML private Button obsluzButton;
    @FXML private Button odrzucButton;
    @FXML private Button odswiezButton;
    @FXML private Button kontaButton;
    @FXML private Button wylogujButton;

    @FXML private void obsluzWybraneZgloszenie() {}
    @FXML private void obsluzOdrzucenie() {}

    @FXML public void odswiezListe() {}
    @FXML public void otworzZarzadzanieKontami() {}
    @FXML public void wyloguj() {}

    // Metody z diagramu klas do uzupełnienia później:
    public void otworzListeZgloszen() {}
    public void otworzObslugeZgloszenia(int idZgloszenia) {}
    public void kliknijOdrzuc(int idZgloszenia, String powodOdrzucenia) {}
}
