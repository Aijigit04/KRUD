package models;

import enams.Genre;

public class Book {
    private long id;
    private String title;
    private double price;
    private int publishedYear;
    private Genre genre;

    public Book(long id, String title, double price, int publishedYear, Genre genre) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.publishedYear = publishedYear;
        this.genre = genre;
    }

    public Book() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", price=" + price +
                ", publishedYear=" + publishedYear +
                ", genre=" + genre +
                '}';
    }
}
