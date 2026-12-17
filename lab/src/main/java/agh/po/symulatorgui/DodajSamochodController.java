package agh.po.symulatorgui;

import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class DodajSamochodController {

    public TextField modelTextField;
    public TextField registrationTextField;
    public ComboBox<RodzajSilnika> engineComboBox;
    public ComboBox<Integer> gearsComboBox;
    public Button confirmButton;
    public Button cancelButton;

    public void setMainController(SamochodController samochodController) {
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

        Silnik silnik = engineComboBox.getValue().utworz();
        Samochod nowy = new Samochod(silnik, new SkrzyniaBiegow())
    }

    public void initialize(){
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();
        engineComboBox.getValue().utworz();

    }
}
