package org.example;

public class Film {
    private String title;
    private int year;
    private String country;
    private String genre;
    private double rentalCost;

    public Film(String title, int year, String country, String genre, double rentalCost) {
        this.title = title;
        this.year = year;
        this.country = country;
        this.genre = genre;
        this.rentalCost = rentalCost;
    }

    public String getTitle() {return title; }
    public int getYear() {return year; }
    public String getCountry() {return country; }
    public String getGenre() {return genre; }
    public double getRentalCost() {return rentalCost; }
    public void setRentalCost(double rentalCost) { this.rentalCost = rentalCost; }

    @Override
    public String toString() {
        return String.format("Фильм: \"%s\" (%d, %s, %s) - прокат: %.2f руб.", title, year, country, genre, rentalCost);
    }
}
