package pl.systemawarii.server.api;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class SerwerHTTP {
    private final int port;
    private final KontrolerUzytkownikow kontrolerUzytkownikow;
    private final KontrolerZgloszen kontrolerZgloszen;
    private HttpServer serwer;

    public SerwerHTTP(int port,
                      KontrolerUzytkownikow kontrolerUzytkownikow,
                      KontrolerZgloszen kontrolerZgloszen) {
        this.port = port;
        this.kontrolerUzytkownikow = kontrolerUzytkownikow;
        this.kontrolerZgloszen = kontrolerZgloszen;
    }

    public void uruchom() {
        try {
            serwer = HttpServer.create(new InetSocketAddress(port), 0);
            serwer.createContext("/api/logowanie", this::obsluzLogowanie);
            serwer.createContext("/api/wylogowanie", this::obsluzWylogowanie);
            serwer.createContext("/api/uzytkownicy", this::obsluzUzytkownikow);
            serwer.createContext("/api/zgloszenia", this::obsluzZgloszenia);
            serwer.setExecutor(null);
            serwer.start();
            System.out.println("Serwer HTTP uruchomiony na porcie " + port + " (http://localhost:" + port + ")");
        } catch (IOException e) {
            System.err.println("Nie udało się uruchomić serwera HTTP: " + e.getMessage());
        }
    }

    public void zatrzymaj() {
        if (serwer != null) {
            serwer.stop(0);
            serwer = null;
            System.out.println("Serwer HTTP został zatrzymany.");
        }
    }

    private void obsluzLogowanie(HttpExchange exchange) throws IOException {
        try {
            if (!"POST".equals(exchange.getRequestMethod())) {
                wyslijOdpowiedz(exchange, 405, "null");
                return;
            }
            String cialo = odczytajCialoZadania(exchange);
            String wynik = kontrolerUzytkownikow.obsluzLogowanie(cialo);
            if (wynik == null) {
                wyslijOdpowiedz(exchange, 401, "null");
            } else {
                wyslijOdpowiedz(exchange, 200, wynik);
            }
        } catch (Exception e) {
            obsluzBladSerwera(exchange, e);
        }
    }

    private void obsluzWylogowanie(HttpExchange exchange) throws IOException {
        try {
            if (!"POST".equals(exchange.getRequestMethod())) {
                wyslijOdpowiedz(exchange, 405, "false");
                return;
            }
            String cialo = odczytajCialoZadania(exchange);
            String wynik = kontrolerUzytkownikow.obsluzWylogowanie(cialo);
            wyslijOdpowiedz(exchange, 200, wynik);
        } catch (Exception e) {
            obsluzBladSerwera(exchange, e);
        }
    }

    private void obsluzUzytkownikow(HttpExchange exchange) throws IOException {
        try {
            String metoda = exchange.getRequestMethod();
            String[] czesci = pobierzCzesciSciezki(exchange);

            if (czesci.length == 3) {
                if ("GET".equals(metoda)) {
                    wyslijOdpowiedz(exchange, 200, kontrolerUzytkownikow.obsluzPobranieUzytkownikow());
                } else if ("POST".equals(metoda)) {
                    String wynik = kontrolerUzytkownikow.obsluzDodanieUzytkownika(odczytajCialoZadania(exchange));
                    wyslijOdpowiedz(exchange, "true".equals(wynik) ? 201 : 400, wynik);
                } else {
                    wyslijOdpowiedz(exchange, 405, "false");
                }
                return;
            }

            if (czesci.length == 4) {
                if (!"DELETE".equals(metoda)) {
                    wyslijOdpowiedz(exchange, 405, "false");
                    return;
                }
                int id = parsujId(czesci[3]);
                if (id <= 0) {
                    wyslijOdpowiedz(exchange, 400, "false");
                    return;
                }
                String wynik = kontrolerUzytkownikow.obsluzUsuniecieUzytkownika(id);
                wyslijOdpowiedz(exchange, "true".equals(wynik) ? 200 : 400, wynik);
                return;
            }

            wyslijOdpowiedz(exchange, 404, "null");
        } catch (Exception e) {
            obsluzBladSerwera(exchange, e);
        }
    }

    private void obsluzZgloszenia(HttpExchange exchange) throws IOException {
        try {
            String metoda = exchange.getRequestMethod();
            String[] czesci = pobierzCzesciSciezki(exchange);

            // /api/zgloszenia
            if (czesci.length == 3) {
                if ("GET".equals(metoda)) {
                    wyslijOdpowiedz(exchange, 200, kontrolerZgloszen.obsluzPobranieWszystkichZgloszen());
                } else if ("POST".equals(metoda)) {
                    String wynik = kontrolerZgloszen.obsluzUtworzenieZgloszenia(odczytajCialoZadania(exchange));
                    wyslijOdpowiedz(exchange, "-1".equals(wynik) ? 400 : 201, wynik);
                } else {
                    wyslijOdpowiedz(exchange, 405, "false");
                }
                return;
            }

            // /api/zgloszenia/mieszkaniec/{id} oraz /api/zgloszenia/pracownik/{id}
            if (czesci.length == 5 && ("mieszkaniec".equals(czesci[3]) || "pracownik".equals(czesci[3]))) {
                if (!"GET".equals(metoda)) {
                    wyslijOdpowiedz(exchange, 405, "[]");
                    return;
                }
                int id = parsujId(czesci[4]);
                if (id <= 0) {
                    wyslijOdpowiedz(exchange, 400, "[]");
                    return;
                }
                String wynik = "mieszkaniec".equals(czesci[3])
                        ? kontrolerZgloszen.obsluzPobranieZgloszenMieszkanca(id)
                        : kontrolerZgloszen.obsluzPobranieZadanPracownika(id);
                wyslijOdpowiedz(exchange, 200, wynik);
                return;
            }

            // /api/zgloszenia/{id}/{akcja}
            if (czesci.length == 5) {
                int id = parsujId(czesci[3]);
                String akcja = czesci[4];
                if (id <= 0) {
                    wyslijOdpowiedz(exchange, 400, "false");
                    return;
                }

                String cialo = odczytajCialoZadania(exchange);
                String wynik;
                switch (akcja) {
                    case "odrzuc" -> wynik = wykonajPut(metoda, () -> kontrolerZgloszen.obsluzOdrzucenie(id, cialo));
                    case "priorytet" -> wynik = wykonajPut(metoda, () -> kontrolerZgloszen.obsluzUstaleniePriorytetu(id, cialo));
                    case "przydzial" -> wynik = wykonajPut(metoda, () -> kontrolerZgloszen.obsluzPrzydzialEkipy(id, cialo));
                    case "status" -> wynik = wykonajPut(metoda, () -> kontrolerZgloszen.obsluzZmianeStatusu(id, cialo));
                    case "dokumentacja" -> wynik = wykonajPut(metoda, () -> kontrolerZgloszen.obsluzDodanieDokumentacji(id, cialo));
                    default -> {
                        wyslijOdpowiedz(exchange, 404, "false");
                        return;
                    }
                }

                if (wynik == null) {
                    wyslijOdpowiedz(exchange, 405, "false");
                } else {
                    wyslijOdpowiedz(exchange, "true".equals(wynik) ? 200 : 400, wynik);
                }
                return;
            }

            wyslijOdpowiedz(exchange, 404, "null");
        } catch (Exception e) {
            obsluzBladSerwera(exchange, e);
        }
    }

    private String wykonajPut(String metoda, java.util.function.Supplier<String> akcja) {
        if (!"PUT".equals(metoda)) {
            return null;
        }
        return akcja.get();
    }

    private String[] pobierzCzesciSciezki(HttpExchange exchange) {
        String sciezka = exchange.getRequestURI().getPath();
        if (sciezka.length() > 1 && sciezka.endsWith("/")) {
            sciezka = sciezka.substring(0, sciezka.length() - 1);
        }
        return sciezka.split("/");
    }

    private int parsujId(String tekst) {
        try {
            return Integer.parseInt(tekst);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String odczytajCialoZadania(HttpExchange exchange) throws IOException {
        try (InputStream is = exchange.getRequestBody()) {
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private void wyslijOdpowiedz(HttpExchange exchange, int kodStatusu, String json) throws IOException {
        byte[] bajty = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        if (bajty.length == 0) {
            exchange.sendResponseHeaders(kodStatusu, -1);
            exchange.close();
            return;
        }
        exchange.sendResponseHeaders(kodStatusu, bajty.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bajty);
        }
    }

    private void obsluzBladSerwera(HttpExchange exchange, Exception e) throws IOException {
        System.err.println("Błąd serwera: " + e.getMessage());
        wyslijOdpowiedz(exchange, 500, "null");
    }
}