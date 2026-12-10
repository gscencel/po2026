package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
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
    public ComboBox carComboBox;
    public Button addCarButton;
    public Button removeCarButton;
    public ImageView carImageView;
    public AnchorPane mapPane;


    @FXML
    private Samochod samochod = new Samochod(new Silnik(6500, "1.8 VTEC", 1300, 100), new SkrzyniaBiegow(6, new Sprzeglo("Sachs", 650, 5), "5MT", 850, 65), new Pozycja(100, 100),"KRA1234", "Civic", 195, 1150);
    @FXML
    private void onStartButton(){
        samochod.wlacz();
        System.out.println("1");
    }
    @FXML
    private void onStopButton(){
        samochod.wylacz();
        System.out.println("2");
    }
    @FXML
    private void onGearUpButton(){
        samochod.wyzszyBieg();
        System.out.println("3");
    }
    @FXML
    private void onGearDownButton(){
        samochod.nizszyBieg();
        System.out.println("4");
    }
    @FXML
    private void onThrottleUpButton(){
        samochod.dodajGazu();
        System.out.println("5");
    }
    @FXML
    private void onThrottleDownButton(){
        samochod.ujmijGazu();
        System.out.println("6");
    }
    @FXML
    private void onPressClutchButton(){
        samochod.wcisnijSprzeglo();
        System.out.println("7");
    }
    @FXML
    private void onReleaseClutchButton(){
        samochod.zwolnijSprzeglo();
        System.out.println("8");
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
        refresh();
    }



}
