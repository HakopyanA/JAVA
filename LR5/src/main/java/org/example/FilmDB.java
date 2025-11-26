package org.example;

import java.util.Arrays;
import java.util.Comparator;

public class FilmDB {

    public static Film[] getExpensiveMovies(Film[] movies) {
        double avg = Arrays.stream(movies).mapToDouble(Film::getRentalCost).average().orElse(0.0);
        return Arrays.stream(movies).filter(m -> m.getRentalCost() > avg).toArray(Film[]::new);
    }

    public static Film getEarliestMovie(Film[] movies) {
        return Arrays.stream(movies).min(Comparator.comparingInt(Film::getYear)).orElse(null);
    }

    public static void sortByTitle(Film[] movies) {
        Arrays.sort(movies, Comparator.comparing(Film::getTitle, String.CASE_INSENSITIVE_ORDER));
    }

    public static Film findByTitle(Film[] movies, String title) {
        return Arrays.stream(movies)
                .filter(m -> m.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }

    public static boolean editRentalCost(Film[] movies, String title, double newCost) {
        Film movie = findByTitle(movies, title);
        if (movie != null) {
            movie.setRentalCost(newCost);
            return true;
        }
        return false;
    }
}