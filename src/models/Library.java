package models;

import java.time.LocalDate;
import java.util.Arrays;

public class Library {
    private long id;
    private String name;
    private String address;
    private LocalDate foundationDate;
    private Book[] books;

    public Library(long id, String name, String address, LocalDate foundationDate, Book[] books) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.foundationDate = foundationDate;
        this.books = books;
    }

    public Library() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getFoundationDate() {
        return foundationDate;
    }

    public void setFoundationDate(LocalDate foundationDate) {
        this.foundationDate = foundationDate;
    }

    public Book[] getBooks() {
        return books;
    }

    public void setBooks(Book[] books) {
        this.books = books;
    }

    @Override
    public String toString() {
        return "Library{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", foundationDate=" + foundationDate +
                ", books=" + Arrays.toString(books) +
                '}';
    }
}
