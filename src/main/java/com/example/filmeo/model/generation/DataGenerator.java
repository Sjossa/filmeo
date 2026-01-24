package com.example.filmeo.model.generation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import com.example.filmeo.model.entity.Film;
import com.example.filmeo.model.entity.Genre;
import com.example.filmeo.model.entity.PLStreaming;
import com.example.filmeo.model.entity.Persons;
import com.example.filmeo.model.entity.Serie;
import com.example.filmeo.model.entity.User;
import com.example.filmeo.model.entity.sousentity.Available;
import com.example.filmeo.model.entity.sousentity.FilmGenre;
import com.example.filmeo.model.entity.sousentity.Nationality;
import com.example.filmeo.model.entity.sousentity.SerieGenre;
import com.example.filmeo.model.repo.FilmGenreRepo;
import com.example.filmeo.model.repo.FilmRepo;
import com.example.filmeo.model.repo.GenreRepo;
import com.example.filmeo.model.repo.NationalityRepo;
import com.example.filmeo.model.repo.PLStreamingRepo;
import com.example.filmeo.model.repo.PersonsRepo;
import com.example.filmeo.model.repo.UserRepo;
import com.github.javafaker.Faker;

@Component
@ConditionalOnProperty(name = "app.generate-data", havingValue = "true", matchIfMissing = false)
public class DataGenerator implements CommandLineRunner {

    @Autowired
    private FilmRepo filmRepo;

    @Autowired
    private GenreRepo genreRepo;

    @Autowired
    private FilmGenreRepo filmGenreRepo;
    @Autowired
    private PersonsRepo personsRepo;
    @Autowired
    private PLStreamingRepo plRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private NationalityRepo nationalityRepo;

    private Faker faker = new Faker();

    @Override
    public void run(String... args) throws Exception {
        // 1️⃣ Nationalities
        List<Nationality> nationalities = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Nationality n = new Nationality();
            n.setName(faker.country().name());
            nationalityRepo.save(n);
            nationalities.add(n);
        }

        // 2️⃣ Genres
        List<Genre> genres = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            Genre g = new Genre();
            g.setId(i);
            g.setName(faker.book().genre());
            genreRepo.save(g);
            genres.add(g);
        }

        // 3️⃣ Persons (acteurs & réalisateurs)
        List<Persons> persons = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            Persons p = new Persons();
            p.setName(faker.name().fullName());
            p.setBirthDate(faker.date().birthday().toInstant()
                    .atZone(java.time.ZoneId.systemDefault())
                    .toLocalDate());
            p.setNationality(faker.options().nextElement(nationalities));
            personsRepo.save(p);
            persons.add(p);
        }

        // 4️⃣ Films
        List<Film> films = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            Film f = new Film();
            f.setTitle(faker.book().title());
            f.setDurationMinutes(faker.number().numberBetween(80, 180));
            f.setReleaseYear(faker.number().numberBetween(1980, 2025));

            // Acteurs & réalisateurs
            Collections.shuffle(persons);
            f.setActors(persons.subList(0, Math.min(10, persons.size())));
            Collections.shuffle(persons);
            f.setDirectors(persons.subList(0, Math.min(5, persons.size())));

            f.setNationality(faker.options().nextElement(nationalities));

            // Cover unique pour tous les films
            f.setCover("image/covers/DeepCover.webp");

            filmRepo.save(f);

            // Genres
            int genreCount = faker.number().numberBetween(1, 4);
            for (int j = 0; j < genreCount; j++) {
                FilmGenre fg = new FilmGenre();
                fg.setFilm(f);
                fg.setGenre(faker.options().nextElement(genres));
                filmGenreRepo.save(fg);
            }

            films.add(f);
        }

        // 5️⃣ Series
        List<Serie> seriesList = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Serie s = new Serie();
            s.setTitle(faker.book().title());
            s.setStart_year(faker.number().numberBetween(2000, 2024));
            s.setEnd_year(faker.bool().bool() ? faker.number().numberBetween(s.getStart_year(), 2025) : null);
            s.setDurationMinutes(faker.number().numberBetween(20, 60));
            // Genre pour SerieGenre
            int genreCount = faker.number().numberBetween(1, 3);
            for (int j = 0; j < genreCount; j++) {
                SerieGenre sg = new SerieGenre();
                sg.setSerie(s);
                sg.setGenre(faker.options().nextElement(genres));
                // sauvegarde via genreRepo si tu as un SerieGenreRepo
            }
            seriesList.add(s);
        }

        // 6️⃣ Users
        List<User> users = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            User u = new User();
            u.setPseudo(faker.name().username());
            u.setEmail(faker.internet().emailAddress());
            u.setPasswordHash("password");
            userRepo.save(u);
            users.add(u);
        }

        // 7️⃣ PLStreaming + Available
        List<PLStreaming> pls = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            PLStreaming pl = new PLStreaming();
            pl.setId(i + 1);
            pl.setName(faker.company().name());
            pl.setUrl(faker.internet().url());
            plRepo.save(pl);
            pls.add(pl);

            // Pour chaque film, créer une disponibilité aléatoire
            for (Film f : films) {
                Available a = new Available();
                a.setFilm(f);
                a.setPl_streaming(pl);
                a.setAvailable(faker.bool().bool());
                // save via AvailableRepo si tu as
            }
        }

        System.out.println("✅ Données de test générées !");
    }
}
