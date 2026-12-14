package main.java.movies.reader;

import main.java.movies.model.Cast;
import main.java.movies.model.Director;
import main.java.movies.model.Movie;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JsonMovieReader implements MovieReader {
    private final Path path;

    public JsonMovieReader(Path path) {
        this.path = path;
    }

    public List<Movie> read() throws IOException {
        String text = Files.readString(path, StandardCharsets.UTF_8);
        try {
            Object root = JsonParser.parse(text);
            List<Movie> movies = new ArrayList<>();
            for (Object item : asList(asMap(root).get("movies"))) {
                movies.add(toMovie(asMap(item)));
            }
            return List.copyOf(movies);
        } catch (IllegalArgumentException | ClassCastException e) {
            throw new IOException("Не удалось разобрать JSON: " + e.getMessage(), e);
        }
    }

    private Movie toMovie(Map<String, Object> m) {
        Director director = null;
        if (m.get("director") != null) {
            director = new Director(asString(asMap(m.get("director")).get("fullName")));
        }
        List<Cast> cast = new ArrayList<>();
        for (Object c : asList(m.get("cast"))) {
            Map<String, Object> actor = asMap(c);
            cast.add(new Cast(asString(actor.get("fullName")), asString(actor.get("role"))));
        }
        return new Movie(
                asString(m.get("name")),
                asInt(m.get("year")),
                asString(m.get("description")),
                director,
                cast);
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> asMap(Object o) {
        return o == null ? Map.of() : (Map<String, Object>) o;
    }

    @SuppressWarnings("unchecked")
    private static List<Object> asList(Object o) {
        return o == null ? List.of() : (List<Object>) o;
    }

    private static String asString(Object o) {
        return o == null ? "" : o.toString();
    }

    private static int asInt(Object o) {
        if (o instanceof Number n) return n.intValue();
        if (o instanceof String s && !s.isBlank()) return Integer.parseInt(s.trim());
        return 0;
    }
}
