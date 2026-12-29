package pl.systemawarii.client;

import javafx.application.Application;
import javafx.stage.Stage;
import pl.systemawarii.client.nawigacja.MenedzerWidokow;

public class KlientApp extends Application {

    @Override
    public void start(Stage stage) {
        MenedzerWidokow.ustawGlowneOkno(stage);
        MenedzerWidokow.przelaczWidok(
                "WidokLogowania.fxml",
                "System Obsługi Zgłoszeń Awarii - Logowanie"
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}