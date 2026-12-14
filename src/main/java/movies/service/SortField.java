package main.java.movies.service;

import main.java.movies.model.Movie;

import java.util.Comparator;

public enum SortField {
    YEAR("году выпуска", Comparator.comparingInt(Movie::getYear)),
    NAME("названию", Comparator.comparing(Movie::getName, String.CASE_INSENSITIVE_ORDER)),
    DIRECTOR("режиссёру", Comparator.comparing(Movie::getDirectorName, String.CASE_INSENSITIVE_ORDER));

    private final String title;
    private final Comparator<Movie> comparator;

    SortField(String title, Comparator<Movie> comparator) {
        this.title = title;
        this.comparator = comparator;
    }

    public String getTitle() {
        return title;
    }

    public Comparator<Movie> comparator(SortOrder order) {
        Comparator<Movie> base = comparator.thenComparing(Movie::getName, String.CASE_INSENSITIVE_ORDER);
        return order == SortOrder.ASC ? base : base.reversed();
    }
}
