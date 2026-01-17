package service;

import models.Book;

public interface BookService {
    //    CRUD
    void addBookToLibrary(long library, Book book);

    Book[] getAllBooksId(long libraryId);

    void updateBookId(long libraryId, long booking, Book newBook);

    void deleteBookId(long libraryId, long booking);
}
