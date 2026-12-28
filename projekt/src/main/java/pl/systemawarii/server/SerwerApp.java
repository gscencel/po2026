package pl.systemawarii.server;

import pl.systemawarii.server.api.KontrolerUzytkownikow;
import pl.systemawarii.server.api.KontrolerZgloszen;
import pl.systemawarii.server.api.SerwerHTTP;
import pl.systemawarii.server.repozytorium.RepozytoriumUzytkownikow;
import pl.systemawarii.server.repozytorium.RepozytoriumZgloszen;
import pl.systemawarii.server.serwis.SerwisUzytkownikow;
import pl.systemawarii.server.serwis.SerwisZgloszen;

public class SerwerApp {
    public static void main(String[] args) {
        int port = 8080;

        RepozytoriumUzytkownikow repoUzytkownikow = new RepozytoriumUzytkownikow();
        RepozytoriumZgloszen repoZgloszen = new RepozytoriumZgloszen();

        SerwisUzytkownikow serwisUzytkownikow = new SerwisUzytkownikow(repoUzytkownikow);
        SerwisZgloszen serwisZgloszen = new SerwisZgloszen(repoZgloszen);

        KontrolerUzytkownikow kontrolerUzytkownikow = new KontrolerUzytkownikow(serwisUzytkownikow);
        KontrolerZgloszen kontrolerZgloszen = new KontrolerZgloszen(serwisZgloszen);

        SerwerHTTP serwer = new SerwerHTTP(port, kontrolerUzytkownikow, kontrolerZgloszen);
        serwer.uruchom();

        Runtime.getRuntime().addShutdownHook(new Thread(serwer::zatrzymaj));
    }
}