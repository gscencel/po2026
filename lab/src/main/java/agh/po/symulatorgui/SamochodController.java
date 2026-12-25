package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class SamochodController implements SamochodListener {
    public TextField modelTextField;
    public TextField registrationNumberTextField;
    public TextField carWeightTextField;
    public TextField speedTextField;
    public Button startButton;
    public Button stopButton;
    public TextField gearboxNameTextField;
    public TextField gearboxPriceTextField;
    public TextField gearboxWeightTextField;
    public TextField gearTextField;
    public Button gearUpButton;
    public Button gearDownButton;
    public TextField engineNameTextField;
    public TextField enginePriceTextField;
    public TextField engineWeightTextField;
    public TextField rpmTextField;
    public Button throttleUpButton;
    public Button throttleDownButton;
    public TextField clutchNameTextField;
    public TextField clutchPriceTextField;
    public TextField clutchWeightTextField;
    public TextField clutchStateTextField;
    public Button pressClutchButton;
    public Button releaseClutchButton;
    public ComboBox<Samochod> carComboBox;
    public Button addCarButton;
    public Button removeCarButton;
    public ImageView carImageView;
    public AnchorPane mapPane;

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    Samochod samochod;

    @FXML
    private void onStartButton(){
        samochod.wlacz();
    }
    @FXML
    private void onStopButton(){
        try {
            samochod.wylacz();
        } catch (Exception e){
            pokazBlad(e.getMessage());
        }
    }
    @FXML
    private void onGearUpButton(){
        try {
            samochod.wyzszyBieg();
        } catch (Exception e){
            pokazBlad(e.getMessage());
        }
    }
    @FXML
    private void onGearDownButton(){
        try {
            samochod.nizszyBieg();
        } catch (Exception e){
            pokazBlad(e.getMessage());
        }
    }
    @FXML
    private void onThrottleUpButton(){
        samochod.dodajGazu();
    }
    @FXML
    private void onThrottleDownButton(){
        samochod.ujmijGazu();
    }
    @FXML
    private void onPressClutchButton(){
        samochod.wcisnijSprzeglo();
    }
    @FXML
    private void onReleaseClutchButton(){
        samochod.zwolnijSprzeglo();
    }


    @Override
    public void update(){
        Platform.runLater(() -> refresh());
    }

    private void ustawAktywny(Samochod nowy){
        if (samochod != null) samochod.removeListener(this);
        samochod=nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }

    private void refresh(){
        modelTextField.setText(samochod.getModel());
        speedTextField.setText(String.valueOf(samochod.getVmax()));
        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getAktualnyBieg()));
        clutchStateTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getStan()));
        rpmTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));
        registrationNumberTextField.setText(samochod.getNrRejestracyjny());
        carWeightTextField.setText(String.valueOf(samochod.getWaga()));
        gearboxNameTextField.setText(samochod.getSkrzynia().getNazwa());
        gearboxPriceTextField.setText(String.valueOf(samochod.getSkrzynia().getCena()));
        gearboxWeightTextField.setText(String.valueOf(samochod.getSkrzynia().getWaga()));
        engineNameTextField.setText(samochod.getSilnik().getNazwa());
        enginePriceTextField.setText(String.valueOf(samochod.getSilnik().getCena()));
        engineWeightTextField.setText(String.valueOf(samochod.getSilnik().getWaga()));
        clutchNameTextField.setText(samochod.getSkrzynia().getSprzeglo().getNazwa());
        clutchPriceTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getCena()));
        clutchWeightTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getWaga()));


        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
    }

    public void initialize(){
        mapPane.setOnMouseClicked(event -> {
            Pozycja cel = new Pozycja(event.getX(), event.getY());
            samochod.jedzDo(cel);
            System.out.println(cel.getX() + "    " + cel.getY());
        });
        samochody.add(new Samochod(new Silnik(7000, "1.8 VTEC", 1300, 100), new SkrzyniaBiegow(6, new Sprzeglo("Sachs", 650, 5), "6MT", 850, 65), new Pozycja(100,100),"KRA12345", "Honda Civic", 0.03, 1150));
        samochody.add(new Samochod(new Silnik(5000, "1.9 TDI", 2300, 115), new SkrzyniaBiegow(5, new Sprzeglo("LUK", 1800, 8), "5MT", 1100, 70), new Pozycja(100,100), "WSZ6767X", "Volkswagen Golf IV", 0.027, 1270));
        samochody.add(new Samochod(new Silnik(6000, "0.65 R2", 1500, 65), new SkrzyniaBiegow(4, new Sprzeglo("Valeo", 450, 4), "4MT", 1300, 55), new Pozycja(100,100), "GDA126P", "Polski Fiat 126p", 0.018, 640));
        carComboBox.setItems(samochody);

        carComboBox.setOnAction(event ->
            ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
        refresh();
    }

    private void pokazBlad(String wiadomosc){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML
    private void onAddCarButton() throws IOException{
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("dodaj-samochod-view.fxml")
        );
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }

    @FXML
    private void onRemoveCarButton(){
        if (carComboBox.getSelectionModel().getSelectedItem() != null) {
            samochody.remove(carComboBox.getSelectionModel().getSelectedItem());
        }
        else{
            pokazBlad("Nie wybrano samochodu");
        }
    }

    public void dodajSamochod(Samochod nowy){
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);
    }

}
