package pl.systemawarii.client.widok;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import pl.systemawarii.shared.RolaUzytkownika;
import pl.systemawarii.shared.Uzytkownik;

public class WidokZarzadzaniaKontami {
    @FXML private TableView<Uzytkownik> uzytkownicyTable;
    @FXML private TableColumn<Uzytkownik, Integer> idColumn;
    @FXML private TableColumn<Uzytkownik, String> loginColumn;
    @FXML private TableColumn<Uzytkownik, RolaUzytkownika> rolaColumn;
    @FXML private Label bladLabel;
    @FXML private Button wrocButton;
    @FXML private Button dodajButton;
    @FXML private Button usunButton;
    @FXML private Button odswiezButton;

    @FXML private void obsluzUsuniecie() {}

    @FXML public void odswiezListe() {}
    @FXML public void otworzDodawanieUzytkownika() {}
    @FXML public void wrocDoListyZgloszen() {}

    // Metody z diagramu klas do uzupełnienia później:
    public void otworzZarzadzanieKontami() {}
    public void usunUzytkownika(int idUzytkownika) {}
}
