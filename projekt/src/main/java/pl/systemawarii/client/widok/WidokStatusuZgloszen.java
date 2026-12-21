package pl.systemawarii.client.widok;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import pl.systemawarii.shared.StatusZgloszenia;
import pl.systemawarii.shared.Zgloszenie;

public class WidokStatusuZgloszen {
    @FXML private TableView<Zgloszenie> zgloszeniaTable;
    @FXML private TableColumn<Zgloszenie, Integer> idColumn;
    @FXML private TableColumn<Zgloszenie, String> kategoriaColumn;
    @FXML private TableColumn<Zgloszenie, String> opisColumn;
    @FXML private TableColumn<Zgloszenie, String> lokalizacjaColumn;
    @FXML private TableColumn<Zgloszenie, StatusZgloszenia> statusColumn;
    @FXML private TableColumn<Zgloszenie, String> priorytetColumn;
    @FXML private TableColumn<Zgloszenie, String> powodOdrzuceniaColumn;
    @FXML private Label uzytkownikLabel;
    @FXML private Label bladLabel;
    @FXML private Button noweZgloszenieButton;
    @FXML private Button odswiezButton;
    @FXML private Button wylogujButton;

    @FXML
    private void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        kategoriaColumn.setCellValueFactory(new PropertyValueFactory<>("kategoria"));
        opisColumn.setCellValueFactory(new PropertyValueFactory<>("opis"));
        lokalizacjaColumn.setCellValueFactory(new PropertyValueFactory<>("lokalizacja"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        priorytetColumn.setCellValueFactory(new PropertyValueFactory<>("priorytet"));
        powodOdrzuceniaColumn.setCellValueFactory(new PropertyValueFactory<>("powodOdrzucenia"));
    }

    @FXML
    public void odswiezListe() {
        bladLabel.setText("");
        // pobranie zgłoszeń z KlientZgloszen i wstawienie do zgloszeniaTable.getItems().setAll(...)
    }

    @FXML
    public void otworzNoweZgloszenie() {
        // otwarcie WidokZgloszenia.fxml
    }

    @FXML
    public void wyloguj() {
        // wylogowanie przez KlientUzytkownikow i powrót do WidokLogowania.fxml
    }
}
