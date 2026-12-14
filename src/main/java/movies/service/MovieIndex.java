package main.java.movies.service;

import main.java.movies.model.Cast;
import main.java.movies.model.Movie;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class MovieIndex {
    private static final Comparator<ActorRole> ROLE_ORDER =
            Comparator.comparing((ActorRole r) -> r.movie().getName(), String.CASE_INSENSITIVE_ORDER)
                    .thenComparingInt(r -> r.movie().getYear())
                    .thenComparing(ActorRole::role, String.CASE_INSENSITIVE_ORDER);

    private final Map<String, Set<ActorRole>> rolesByActor = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    private final Map<String, List<Movie>> moviesByDirector = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    private final Map<Integer, List<Movie>> moviesByYear = new TreeMap<>();

    public MovieIndex(List<Movie> movies) {
        for (Movie movie : movies) {
            String director = movie.getDirectorName().trim();
            if (!director.isEmpty()) {
                moviesByDirector.computeIfAbsent(director, k -> new ArrayList<>()).add(movie);
            }
            moviesByYear.computeIfAbsent(movie.getYear(), k -> new ArrayList<>()).add(movie);

            for (Cast cast : movie.getCast()) {
                String actor = cast.getFullName().trim();
                if (actor.isEmpty()) continue;
                rolesByActor.computeIfAbsent(actor, k -> new TreeSet<>(ROLE_ORDER))
                        .add(new ActorRole(movie, cast.getRole().trim()));
            }
        }
    }

    public List<Movie> moviesByActor(String actor) {
        Set<ActorRole> roles = rolesByActor.get(key(actor));
        if (roles == null) return List.of();
        List<Movie> result = new ArrayList<>();
        for (ActorRole r : roles) {
            if (!result.contains(r.movie())) {   // актёр мог играть 2 роли в одном фильме
                result.add(r.movie());
            }
        }
        return Collections.unmodifiableList(result);
    }

    public List<Movie> moviesByDirector(String director) {
        return List.copyOf(moviesByDirector.getOrDefault(key(director), List.of()));
    }

    public List<Movie> moviesByYear(int year) {
        return List.copyOf(moviesByYear.getOrDefault(year, List.of()));
    }

    public List<ActorRole> rolesOfActor(String actor) {
        return List.copyOf(rolesByActor.getOrDefault(key(actor), Set.of()));
    }

    public Map<String, List<ActorRole>> allActorsWithRoles() {
        Map<String, List<ActorRole>> result = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        rolesByActor.forEach((actor, roles) -> result.put(actor, List.copyOf(roles)));
        return Collections.unmodifiableMap(result);
    }

    private static String key(String s) {
        return s == null ? "" : s.trim();
    }
}
