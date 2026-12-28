package pl.systemawarii.client.nawigacja;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pl.systemawarii.client.widok.WidokObslugiZgloszenia;
import pl.systemawarii.client.widok.WidokZmianyStatusu;

import java.io.IOException;
import java.net.URL;

public class MenedzerWidokow {
    private static Stage glowneOkno;

    public static void ustawGlowneOkno(Stage stage) {
        glowneOkno = stage;
    }

    public static void przelaczWidok(String plikFxml, String tytul) {
        if (glowneOkno == null) {
            System.err.println("Główne okno nie zostało ustawione w MenedzerWidokow.");
            return;
        }
        try {
            FXMLLoader loader = utworzLoader(plikFxml);
            if (loader == null) {
                return;
            }
            Parent root = loader.load();
            glowneOkno.setScene(new Scene(root));
            glowneOkno.setTitle(tytul);
            glowneOkno.sizeToScene();
            glowneOkno.centerOnScreen();
            glowneOkno.show();
        } catch (IOException e) {
            System.err.println("Nie udało się wczytać widoku " + plikFxml + ": " + e.getMessage());
        }
    }

    public static void otworzOknoModalne(String plikFxml, String tytul) {
        try {
            FXMLLoader loader = utworzLoader(plikFxml);
            if (loader == null) {
                return;
            }
            Parent root = loader.load();
            Stage okno = utworzOknoModalne(root, tytul);
            okno.showAndWait();
        } catch (IOException e) {
            System.err.println("Nie udało się otworzyć okna " + plikFxml + ": " + e.getMessage());
        }
    }

    public static void otworzObslugeZgloszenia(int idZgloszenia) {
        try {
            FXMLLoader loader = utworzLoader("WidokObslugiZgloszenia.fxml");
            if (loader == null) {
                return;
            }
            Parent root = loader.load();
            WidokObslugiZgloszenia kontroler = loader.getController();
            kontroler.ustawIdZgloszenia(idZgloszenia);

            Stage okno = utworzOknoModalne(root, "Obsługa zgłoszenia");
            okno.showAndWait();
        } catch (IOException e) {
            System.err.println("Nie udało się otworzyć okna obsługi zgłoszenia: " + e.getMessage());
        }
    }

    public static void otworzZmianeStatusu(int idZgloszenia) {
        try {
            FXMLLoader loader = utworzLoader("WidokZmianyStatusu.fxml");
            if (loader == null) {
                return;
            }
            Parent root = loader.load();
            WidokZmianyStatusu kontroler = loader.getController();
            kontroler.ustawIdZgloszenia(idZgloszenia);

            Stage okno = utworzOknoModalne(root, "Zmiana statusu zgłoszenia");
            okno.showAndWait();
        } catch (IOException e) {
            System.err.println("Nie udało się otworzyć okna zmiany statusu: " + e.getMessage());
        }
    }

    private static FXMLLoader utworzLoader(String plikFxml) {
        String sciezka = "/widoki/" + plikFxml;
        URL zasob = MenedzerWidokow.class.getResource(sciezka);
        if (zasob == null) {
            System.err.println("Nie znaleziono pliku FXML: " + sciezka);
            return null;
        }
        return new FXMLLoader(zasob);
    }

    private static Stage utworzOknoModalne(Parent root, String tytul) {
        Stage okno = new Stage();
        okno.setTitle(tytul);
        okno.setScene(new Scene(root));
        okno.initModality(Modality.APPLICATION_MODAL);
        if (glowneOkno != null) {
            okno.initOwner(glowneOkno);
        }
        okno.setResizable(false);
        return okno;
    }
}