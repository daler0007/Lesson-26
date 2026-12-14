package main.java.movies.service;

import main.java.movies.model.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MovieService {
    private final List<Movie> movies;
    private final MovieIndex index;

    public MovieService(List<Movie> movies) {
        this.movies = List.copyOf(movies);
        this.index = new MovieIndex(this.movies);
    }

    public MovieIndex index() {
        return index;
    }

    public List<Movie> getAll() {
        return movies;
    }

    public SearchResult searchByName(String query) {
        String q = normalize(query);
        if (q.isEmpty()) {
            return new SearchResult(List.of(), List.of());
        }
        List<Movie> exact = new ArrayList<>();
        List<Movie> partial = new ArrayList<>();
        for (Movie movie : movies) {
            String name = normalize(movie.getName());
            if (name.equals(q)) {
                exact.add(movie);
            } else if (name.contains(q)) {
                partial.add(movie);
            }
        }
        return new SearchResult(List.copyOf(exact), List.copyOf(partial));
    }

    public List<Movie> sorted(SortField field, SortOrder order) {
        List<Movie> copy = new ArrayList<>(movies);
        copy.sort(field.comparator(order));
        return List.copyOf(copy);
    }

    private static String normalize(String s) {
        return s == null ? "" : s.trim().toLowerCase(Locale.ROOT);
    }
}
