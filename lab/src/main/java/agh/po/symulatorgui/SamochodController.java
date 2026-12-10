package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

public class SamochodController {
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
        refresh();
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
        refresh();
    }
    @FXML
    private void onGearDownButton(){
        try {
            samochod.nizszyBieg();
        } catch (Exception e){
            pokazBlad(e.getMessage());
        }
        refresh();
    }
    @FXML
    private void onThrottleUpButton(){
        samochod.dodajGazu();
        refresh();
    }
    @FXML
    private void onThrottleDownButton(){
        samochod.ujmijGazu();
        refresh();
    }
    @FXML
    private void onPressClutchButton(){
        samochod.wcisnijSprzeglo();
        refresh();
    }
    @FXML
    private void onReleaseClutchButton(){
        samochod.zwolnijSprzeglo();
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
        carImageView.setTranslateX(samochod.getPozycja().getY());
    }

    public void initialize(){
        samochody.add(new Samochod(new Silnik(7000, "1.8 VTEC", 1300, 100), new SkrzyniaBiegow(6, new Sprzeglo("Sachs", 650, 5), "6MT", 850, 65), new Pozycja(100,100),"KRA12345", "Honda Civic", 195, 1150));
        samochody.add(new Samochod(new Silnik(5000, "1.9 TDI", 2300, 115), new SkrzyniaBiegow(5, new Sprzeglo("LUK", 1800, 8), "5MT", 1100, 70), new Pozycja(100,100), "WSZ6767X", "Volkswagen Golf IV", 185, 1270));
        samochody.add(new Samochod(new Silnik(6000, "0.65 R2", 1500, 65), new SkrzyniaBiegow(4, new Sprzeglo("Valeo", 450, 4), "4MT", 1300, 55), new Pozycja(100,100), "GDA126P", "Polski Fiat 126p", 105, 640));
        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();
        refresh();
        carComboBox.setOnAction(event -> {
            samochod = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });
        refresh();
    }

    private void pokazBlad(String wiadomosc){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

}
