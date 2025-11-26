package org.example;

public class Main {
    public static void main(String[] args) {
    Film[] movies = {
            new Film("Титаник", 1997, "США", "драма", 150.0),
            new Film("Аватар", 2009, "США", "фантастика", 300.0),
            new Film("Брат", 1997, "Россия", "боевик", 50.0),
            new Film("Ирония судьбы", 1975, "СССР", "комедия", 20.0),
            new Film("Гарри Поттер", 2001, "Великобритания", "фэнтези", 200.0)
    };

    demo(movies.clone());

    }

    private static void demo(Film[] movies) {
        utils.print("Исходный массив:");
        printArray(movies);

        utils.print("\n1. Фильмы с прокатом выше среднего:");
        printArray(FilmDB.getExpensiveMovies(movies));

        utils.print("\n2. Самый ранний фильм:");
        Film earliest = FilmDB.getEarliestMovie(movies);
        utils.print(earliest.toString());

        utils.print("\n3. После сортировки по названию:");
        FilmDB.sortByTitle(movies);
        printArray(movies);

        utils.print("\n4. Поиск фильма 'Аватар':");
        Film found = FilmDB.findByTitle(movies, "Аватар");
        utils.print(found.toString());

        utils.print("\n5. Меняем прокат 'Брата' на 100 руб:");
        FilmDB.editRentalCost(movies, "Брат", 100.0);
        printArray(movies);
    }

    private static void printArray(Film[] arr) {
        for (Film m : arr) {
            utils.print("  • " + m);
        }
    }
}