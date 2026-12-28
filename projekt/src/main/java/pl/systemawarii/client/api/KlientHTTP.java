package pl.systemawarii.client.api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class KlientHTTP {
    private static final HttpClient HTTP_CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    private final String adresSerwera;
    private String tokenSesji;

    public KlientHTTP() {
        this("http://localhost:8080");
    }

    public KlientHTTP(String adresSerwera) {
        if (adresSerwera.endsWith("/")) {
            this.adresSerwera = adresSerwera.substring(0, adresSerwera.length() - 1);
        } else {
            this.adresSerwera = adresSerwera;
        }
    }

    public String getTokenSesji() {
        return tokenSesji;
    }

    public void setTokenSesji(String tokenSesji) {
        this.tokenSesji = tokenSesji;
    }

    public String wyslijGet(String sciezka) {
        HttpRequest zadanie = utworzBuilder(sciezka).GET().build();
        return wyslijZadanie(zadanie);
    }

    public String wyslijPost(String sciezka, String daneJSON) {
        String cialo = daneJSON == null ? "" : daneJSON;
        HttpRequest zadanie = utworzBuilder(sciezka)
                .header("Content-Type", "application/json; charset=UTF-8")
                .POST(HttpRequest.BodyPublishers.ofString(cialo, StandardCharsets.UTF_8))
                .build();
        return wyslijZadanie(zadanie);
    }

    public String wyslijPut(String sciezka, String daneJSON) {
        String cialo = daneJSON == null ? "" : daneJSON;
        HttpRequest zadanie = utworzBuilder(sciezka)
                .header("Content-Type", "application/json; charset=UTF-8")
                .PUT(HttpRequest.BodyPublishers.ofString(cialo, StandardCharsets.UTF_8))
                .build();
        return wyslijZadanie(zadanie);
    }

    public String wyslijDelete(String sciezka) {
        HttpRequest zadanie = utworzBuilder(sciezka).DELETE().build();
        return wyslijZadanie(zadanie);
    }

    private HttpRequest.Builder utworzBuilder(String sciezka) {
        String pelnaSciezka = sciezka.startsWith("/") ? sciezka : "/" + sciezka;
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(adresSerwera + pelnaSciezka))
                .timeout(Duration.ofSeconds(5));

        if (tokenSesji != null && !tokenSesji.isBlank()) {
            builder.header("Authorization", "Bearer " + tokenSesji);
        }
        return builder;
    }

    private String wyslijZadanie(HttpRequest zadanie) {
        try {
            HttpResponse<String> odpowiedz = HTTP_CLIENT.send(
                    zadanie,
                    HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)
            );
            return odpowiedz.body();
        } catch (IOException e) {
            System.err.println("Błąd połączenia z serwerem: " + e.getMessage());
            return null;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Przerwano połączenie z serwerem: " + e.getMessage());
            return null;
        }
    }
}