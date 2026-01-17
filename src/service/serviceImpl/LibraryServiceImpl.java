package service.serviceImpl;

import models.Book;
import models.Library;
import service.LibraryService;

public class LibraryServiceImpl implements LibraryService {
    //    BAZA
    Library[] libraries = new Library[3];
    int count = 0;

    @Override
    public void createLibrary(Library library) {
        libraries[count++] = library;
    }

    @Override
    public Library[] getAllLibrary() {
        return libraries;
    }

    @Override
    public Library getLibraryById(long id) {
        try {
            if (id < 0 || id == 0) {
                throw new RuntimeException("Id ters san bolboshu kerek jana 0 go barabar bolbodhu kerek");
            }
            for (Library library : libraries) {
                if (library.getId() == id) {
                    return library;
                }

            }throw new NullPointerException("Myndai id menen library bazada jok");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public void updateLibrary(long id, Library newLibrary) {
        for (int i = 0; i < libraries.length; i++) {
            if (libraries[i] != null && libraries[i].getId() == id) {
                libraries[i] = newLibrary;
                System.out.println("Library updated!");
                return;
            }
        }
        System.out.println("Library not found!");
    }

    @Override
    public void deleteLibrary(long id) {
        for (int i = 0; i < libraries.length; i++) {
            if (libraries[i] != null && libraries[i].getId() == id) {
                libraries[i] = null;
                System.out.println("Library deleted!");
                return;
            }
        }
        System.out.println("Library not found!");
    }
}




