package com.alura.appmusica;

import com.alura.appmusica.app.App;
import com.alura.appmusica.repository.ArtistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AppMusicaApplication implements CommandLineRunner {
    @Autowired
    private ArtistRepository artistRepository;

    public static void main(String[] args) {
        SpringApplication.run(AppMusicaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        App app = new App(artistRepository);
        app.showMenu();
    }
}
