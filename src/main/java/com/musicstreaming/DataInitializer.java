package com.musicstreaming;

import com.musicstreaming.model.*;
import com.musicstreaming.service.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserService userService;
    private final ArtistService artistService;
    private final AlbumService albumService;
    private final SongService songService;

    public DataInitializer(UserService userService, ArtistService artistService, AlbumService albumService, SongService songService) {
        this.userService = userService;
        this.artistService = artistService;
        this.albumService = albumService;
        this.songService = songService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userService.findByUsername("admin") == null) {
            userService.registerUser("admin", "adminpass", "admin@example.com", Role.ADMIN);
            System.out.println("Created default admin user: admin/adminpass");
        }
    }
}
