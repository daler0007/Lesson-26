package main.java.movies;

import main.java.movies.model.Movie;
import main.java.movies.reader.JsonMovieReader;
import main.java.movies.reader.MovieReader;
import main.java.movies.service.MovieService;
import main.java.movies.ui.ConsoleMenu;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Path file = Path.of(args.length > 0 ? args[0] : "data/movies.json");
        MovieReader reader = new JsonMovieReader(file);

        List<Movie> movies;
        try {
            movies = reader.read();
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла " + file.toAbsolutePath() + ": " + e.getMessage());
            return;
        }

        MovieService service = new MovieService(movies);
        new ConsoleMenu(service, new Scanner(System.in)).run();
    }
}
