package main.java.movies.ui;

import main.java.movies.model.Movie;

import java.util.List;

public class MoviePrinter {

    public void printList(List<Movie> movies) {
        if (movies.isEmpty()) {
            System.out.println("  (пусто)");
            return;
        }
        System.out.printf("  %-4s %-45s %-6s %s%n", "№", "Название", "Год", "Режиссёр");
        System.out.println("  " + "-".repeat(85));
        int i = 1;
        for (Movie m : movies) {
            System.out.printf("  %-4d %-45s %-6d %s%n", i++, cut(m.getName(), 45), m.getYear(), m.getDirectorName());
        }
        System.out.println("  Всего: " + movies.size());
    }

    private static String cut(String s, int max) {
        return s.length() <= max ? s : s.substring(0, max - 1) + "…";
    }
}
