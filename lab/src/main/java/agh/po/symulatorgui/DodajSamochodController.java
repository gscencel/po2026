package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.ArrayList;

public class DodajSamochodController {

    public TextField modelTextField;
    public TextField registrationTextField;
    public ComboBox<RodzajSilnika> engineComboBox;
    public ComboBox<Integer> gearsComboBox;
    public Button confirmButton;
    public Button cancelButton;

    SamochodController mainController;

    public void setMainController(SamochodController samochodController) {
        mainController = samochodController;
    }

    public enum RodzajSilnika{
        BENZYNOWY(6500, "1.6 8V", 6000, 120),
        DIESEL(4500, "2.0 TDI", 9500, 165);

        private final String nazwa;
        private final int waga;
        private final int cena;
        private final int maxObroty;

        RodzajSilnika(int maxObroty, String nazwa, int cena, int waga){
            this.nazwa = nazwa;
            this.waga = waga;
            this.cena = cena;
            this.maxObroty = maxObroty;
        }

        public Silnik utworz(){
            return new Silnik(maxObroty, nazwa, cena, waga);
        }

        @Override
        public String toString(){
            return nazwa;
        }
    }


    @FXML
    private void onConfirmButton(){
        String model = modelTextField.getText().trim();
        if (model.isEmpty()){
            new Alert(Alert.AlertType.ERROR, "Podaj model").showAndWait();
            return;
        }
        String rejestr = registrationTextField.getText().trim();
        boolean czyIstnieje = false;
        for (Samochod s : mainController.carComboBox.getItems()){
            if (s.getNrRejestracyjny().equalsIgnoreCase(rejestr)){
                czyIstnieje = true;
                break;
            }
        }
        if (rejestr.isEmpty() || czyIstnieje){
            new Alert(Alert.AlertType.ERROR, "Podaj unikalny nr rejestracyjny").showAndWait();
            return;
        }
        if (engineComboBox.getValue() == null || gearsComboBox.getValue() == null){
            new Alert(Alert.AlertType.ERROR, "Wybierz silnik i liczbę biegów").showAndWait();
        }

        Silnik silnik = engineComboBox.getValue().utworz();
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(gearsComboBox.getValue(), new Sprzeglo("OEM", 800, 7), "OEM", 2500, 50);
        Samochod nowy = new Samochod(silnik, skrzynia, new Pozycja(100,100), rejestr, model, 0.035, 1500);
        mainController.dodajSamochod(nowy);
        ((Stage) confirmButton.getScene().getWindow()).close();
    }

    @FXML
    private void onCancelButton(){
        ((Stage) cancelButton.getScene().getWindow()).close();
    }

    public void initialize(){
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();

        gearsComboBox.getItems().addAll(4,5,6);
        gearsComboBox.getSelectionModel().select(Integer.valueOf(5));

    }
}
