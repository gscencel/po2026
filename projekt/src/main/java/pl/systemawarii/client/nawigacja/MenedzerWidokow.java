package pl.systemawarii.client.nawigacja;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pl.systemawarii.client.widok.WidokObslugiZgloszenia;
import pl.systemawarii.client.widok.WidokZmianyStatusu;

import java.io.IOException;

public class MenedzerWidokow {

    private static Stage glowneOkno;

    // Wywoływane raz przy starcie aplikacji w KlientApp
    public static void ustawGlowneOkno(Stage stage) {
        glowneOkno = stage;
    }

    // 1. Przełączanie widoku w tym samym oknie
    public static void przelaczWidok(String nazwaPliku, String tytul) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    MenedzerWidokow.class.getResource("/widoki/" + nazwaPliku)
            );
            Parent root = loader.load();
            glowneOkno.setTitle(tytul);
            glowneOkno.setScene(new Scene(root));
            glowneOkno.centerOnScreen();
            glowneOkno.show();
        } catch (IOException e) {
            throw new RuntimeException("Nie udało się załadować widoku: " + nazwaPliku, e);
        }
    }

    // 2. Otwieranie prostego okienka modalnego (np. WidokZgloszenia, WidokDodawaniaUzytkownika)
    public static void otworzOknoModalne(String nazwaPliku, String tytul) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    MenedzerWidokow.class.getResource("/widoki/" + nazwaPliku)
            );
            Parent root = loader.load();
            Stage okno = new Stage();
            okno.setTitle(tytul);
            okno.initOwner(glowneOkno);
            okno.initModality(Modality.APPLICATION_MODAL);
            okno.setScene(new Scene(root));
            okno.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException("Nie udało się otworzyć okna: " + nazwaPliku, e);
        }
    }

    // 3. Przykład okienka, do którego trzeba przekazać dane (np. idZgloszenia)
    public static void otworzObslugeZgloszenia(int idZgloszenia) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    MenedzerWidokow.class.getResource("/widoki/WidokObslugiZgloszenia.fxml")
            );
            Parent root = loader.load();

            WidokObslugiZgloszenia kontroler = loader.getController();
            kontroler.otworzFormularz(idZgloszenia); // ustawiamy ID PRZED pokazaniem okna

            Stage okno = new Stage();
            okno.setTitle("Obsługa zgłoszenia");
            okno.initOwner(glowneOkno);
            okno.initModality(Modality.APPLICATION_MODAL);
            okno.setScene(new Scene(root));
            okno.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException("Nie udało się otworzyć obsługi zgłoszenia", e);
        }
    }

    // 4. Okienko zmiany statusu z przekazaniem idZgloszenia
    public static void otworzZmianeStatusu(int idZgloszenia) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    MenedzerWidokow.class.getResource("/widoki/WidokZmianyStatusu.fxml")
            );
            Parent root = loader.load();

            WidokZmianyStatusu kontroler = loader.getController();
            kontroler.otworzFormularz(idZgloszenia);

            Stage okno = new Stage();
            okno.setTitle("Zmiana statusu zgłoszenia");
            okno.initOwner(glowneOkno);
            okno.initModality(Modality.APPLICATION_MODAL);
            okno.setScene(new Scene(root));
            okno.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException("Nie udało się otworzyć zmiany statusu", e);
        }
    }
}