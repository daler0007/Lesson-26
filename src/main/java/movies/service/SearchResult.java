package main.java.movies.service;

import main.java.movies.model.Movie;

import java.util.List;

public record SearchResult(List<Movie> exact, List<Movie> partial) {
    public boolean isEmpty() {
        return exact.isEmpty() && partial.isEmpty();
    }
}
