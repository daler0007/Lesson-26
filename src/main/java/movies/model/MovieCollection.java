package main.java.movies.model;

import java.util.Collections;
import java.util.List;

public class MovieCollection {
    private List<Movie> movies;

    public List<Movie> getMovies() {
        return movies == null ? Collections.emptyList() : movies;
    }
}
