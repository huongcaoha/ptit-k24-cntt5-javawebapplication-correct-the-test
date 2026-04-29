package org.example.artworkmanagement;

import org.example.artworkmanagement.service.ArtworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ArtworkManagementApplication implements CommandLineRunner {
    @Autowired
    private ArtworkService artworkService ;

    public static void main(String[] args) {
        SpringApplication.run(ArtworkManagementApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        artworkService.dataSeed();
    }
}
