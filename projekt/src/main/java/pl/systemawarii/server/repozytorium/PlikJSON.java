package pl.systemawarii.server.repozytorium;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class PlikJSON {
    private final String nazwaPliku;

    public PlikJSON(String nazwaPliku) {
        this.nazwaPliku = nazwaPliku;
    }

    public synchronized String odczytajDane() {
        try {
            Path sciezka = Path.of(nazwaPliku);
            if (!Files.exists(sciezka)) {
                return "[]";
            }
            String zawartosc = Files.readString(sciezka, StandardCharsets.UTF_8);
            if (zawartosc == null || zawartosc.isBlank()) {
                return "[]";
            }
            return zawartosc;
        } catch (IOException e) {
            System.err.println("Błąd odczytu pliku " + nazwaPliku + ": " + e.getMessage());
            return "[]";
        }
    }

    public synchronized boolean zapiszDane(String daneJSON) {
        try {
            Path sciezka = Path.of(nazwaPliku);
            Path katalog = sciezka.getParent();
            if (katalog != null && !Files.exists(katalog)) {
                Files.createDirectories(katalog);
            }
            Files.writeString(sciezka, daneJSON, StandardCharsets.UTF_8);
            return true;
        } catch (IOException e) {
            System.err.println("Błąd zapisu pliku " + nazwaPliku + ": " + e.getMessage());
            return false;
        }
    }
}