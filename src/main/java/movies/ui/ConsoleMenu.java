package main.java.movies.ui;

import main.java.movies.service.ActorRole;
import main.java.movies.service.MovieService;
import main.java.movies.service.SearchResult;
import main.java.movies.service.SortField;
import main.java.movies.service.SortOrder;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ConsoleMenu {
    private final MovieService service;
    private final MoviePrinter printer = new MoviePrinter();
    private final Scanner scanner;

    public ConsoleMenu(MovieService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void run() {
        while (true) {
            printMenu();
            String choice = readLine("Выберите пункт: ");
            if (choice == null) {
                return;
            }
            switch (choice) {
                case "1" -> printer.printList(service.getAll());
                case "2" -> search();
                case "3" -> sort();
                case "4" -> moviesByActor();
                case "5" -> moviesByDirector();
                case "6" -> moviesByYear();
                case "7" -> rolesOfActor();
                case "8" -> allActors();
                case "0" -> {
                    System.out.println("До свидания!");
                    return;
                }
                default -> System.out.println("Нет такого пункта, попробуйте ещё раз.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("===== Коллекция фильмов =====");
        System.out.println("1. Показать все фильмы");
        System.out.println("2. Найти фильм по названию");
        System.out.println("3. Отсортировать коллекцию");
        System.out.println("4. Фильмы с участием актёра");
        System.out.println("5. Фильмы режиссёра");
        System.out.println("6. Фильмы определённого года");
        System.out.println("7. Фильмы и роли актёра");
        System.out.println("8. Все актёры и их роли");
        System.out.println("0. Выход");
    }

    private void moviesByActor() {
        String actor = readLine("Имя актёра: ");
        if (actor == null) return;
        printer.printList(service.index().moviesByActor(actor));
    }

    private void moviesByDirector() {
        String director = readLine("Имя режиссёра: ");
        if (director == null) return;
        printer.printList(service.index().moviesByDirector(director));
    }

    private void moviesByYear() {
        String line = readLine("Год выпуска фильма: ");
        if (line == null) return;
        try {
            printer.printList(service.index().moviesByYear(Integer.parseInt(line.trim())));
        } catch (NumberFormatException e) {
            System.out.println("Год должен быть числом.");
        }
    }

    private void rolesOfActor() {
        String actor = readLine("Имя актёра: ");
        if (actor == null) return;
        List<ActorRole> roles = service.index().rolesOfActor(actor);
        if (roles.isEmpty()) {
            System.out.println("Актёр не найден.");
            return;
        }
        for (ActorRole r : roles) {
            System.out.printf("  %-40s роль: %s%n", r.movie().getName() + " (" + r.movie().getYear() + ")", r.role());
        }
    }

    private void allActors() {
        Map<String, List<ActorRole>> all = service.index().allActorsWithRoles();
        if (all.isEmpty()) {
            System.out.println("  (пусто)");
            return;
        }
        all.forEach((actor, roles) -> {
            System.out.println(actor);
            for (ActorRole r : roles) {
                System.out.println("    - " + r);
            }
        });
        System.out.println("Всего актёров: " + all.size());
    }

    private void search() {
        String query = readLine("Введите название (полностью или часть): ");
        if (query == null || query.isBlank()) {
            System.out.println("Пустой запрос.");
            return;
        }
        SearchResult result = service.searchByName(query);
        if (result.isEmpty()) {
            System.out.println("Ничего не найдено.");
            return;
        }
        System.out.println("Полное совпадение:");
        printer.printList(result.exact());
        System.out.println("Частичное совпадение:");
        printer.printList(result.partial());
    }

    private void sort() {
        SortField[] fields = SortField.values();
        System.out.println("Сортировать по:");
        for (int i = 0; i < fields.length; i++) {
            System.out.printf("%d. %s%n", i + 1, fields[i].getTitle());
        }
        int f = readNumber("Поле: ", 1, fields.length);
        if (f < 0) return;

        System.out.println("1. По возрастанию");
        System.out.println("2. По убыванию");
        int o = readNumber("Порядок: ", 1, 2);
        if (o < 0) return;

        SortOrder order = o == 1 ? SortOrder.ASC : SortOrder.DESC;
        printer.printList(service.sorted(fields[f - 1], order));
    }

    private int readNumber(String prompt, int min, int max) {
        String line = readLine(prompt);
        try {
            int n = Integer.parseInt(line == null ? "" : line.trim());
            if (n >= min && n <= max) return n;
        } catch (NumberFormatException ignored) {
        }
        System.out.println("Ожидалось число от " + min + " до " + max + ".");
        return -1;
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : null;
    }
}
