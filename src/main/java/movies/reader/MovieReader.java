package main.java.movies.reader;

import main.java.movies.model.Movie;

import java.io.IOException;
import java.util.List;

public interface MovieReader {
    List<Movie> read() throws IOException;
}
