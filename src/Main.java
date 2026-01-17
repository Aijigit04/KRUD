import models.Library;
import service.LibraryService;
import service.serviceImpl.LibraryServiceImpl;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//       *CRUD

//     C: create: save, add -  создавать  базага данный кошот

//     R: read: getAll, getById - читать  данныйларды же данныйды алып чыгат/корсотуу

//     U: update:                 обновлять  базада бар нерсенин атын озгортот

//     D: delete:                 базада  даннныйды очурот */

        LibraryService libraryService = new LibraryServiceImpl();
        Scanner scanner = new Scanner(System.in);
        boolean isTrue = true;
        while (isTrue) {
            System.out.println("""
                    1.create Library
                    2.get all Library
                    3.get by id
                    4.update Library
                    5.delete Library
                    """);

            System.out.println("Choose cmmand: ");
            int choice = new Scanner(System.in).nextInt();
            switch (choice) {
                case 1: {
//                жаны обьект туздук
                    Library library = new Library();
//                    обтект толтурдук
                    System.out.println("Write id: ");
                    library.setId(new Scanner(System.in).nextLong());
                    System.out.println("Write name: ");
                    library.setName(new Scanner(System.in).nextLine());
                    System.out.println("Write address: ");
                    library.setAddress(new Scanner(System.in).nextLine());
                    System.out.println("Write: ");
                    library.setFoundationDate(LocalDate.parse(new Scanner(System.in).nextLine()));
//                 методун параметрине жаны тузулгон обьекти салып бердик, дальше ал обьекти базага сактайт
                    libraryService.createLibrary(library);
                }
                break;

                case 2: {
                    System.out.println(Arrays.toString(libraryService.getAllLibrary()));
                }
                break;

                case 3: {
                    System.out.println("Izdesh kerek bolgon id jaz:");
                    System.out.println(libraryService.getLibraryById(new Scanner(System.in).nextLong()));
                }
                break;

                case 4: {
                    System.out.print("Write old id: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();

                    Library newLibrary = new Library();
                    newLibrary.setId(id);

                    System.out.print("Write new name: ");
                    newLibrary.setName(scanner.nextLine());

                    System.out.print("Write new address: ");
                    newLibrary.setAddress(scanner.nextLine());

                    System.out.print("Write new foundation date: ");
                    newLibrary.setFoundationDate(LocalDate.parse(scanner.nextLine()));

                    libraryService.updateLibrary(id, newLibrary);
                }

                case 5: {
                    System.out.print("Write id: ");
                    libraryService.deleteLibrary(scanner.nextLong());
                }
                case 6: {
                    isTrue = false;


                }
            }
        }
    }
}