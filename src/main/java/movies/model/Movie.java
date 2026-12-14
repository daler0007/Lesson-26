package main.java.movies.model;

import java.util.Collections;
import java.util.List;

public class Movie {
    private String name;
    private int year;
    private String description;
    private Director director;
    private List<Cast> cast;

    public Movie(String name, int year, String description, Director director, List<Cast> cast) {
        this.name = name;
        this.year = year;
        this.description = description;
        this.director = director;
        this.cast = cast;
    }

    public String getName() {
        return name == null ? "" : name;
    }

    public int getYear() {
        return year;
    }

    public String getDescription() {
        return description == null ? "" : description;
    }

    public Director getDirector() {
        return director;
    }

    public String getDirectorName() {
        return director == null ? "" : director.getFullName();
    }

    public List<Cast> getCast() {
        return cast == null ? Collections.emptyList() : Collections.unmodifiableList(cast);
    }

    public String toString() {
        return String.format("%s (%d), режиссёр: %s", getName(), year, getDirectorName());
    }
}
