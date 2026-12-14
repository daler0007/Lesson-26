package main.java.movies.service;

import main.java.movies.model.Movie;

public record ActorRole(Movie movie, String role) {
    public String toString() {
        return String.format("%s (%s, %d)", role, movie.getName(), movie.getYear());
    }
}
