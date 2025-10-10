package service;

import model.Librarian;

public class LibrarianService {
    private LibraryService libraryService;
    public LibrarianService(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    public void addBook(Librarian librarian, String bookName, String bookAuthor ) {
        if(librarian == null) {
            System.out.println("unauthorized transaction");
            return;
        }
        libraryService.addBook(bookName, bookAuthor);
    }

    public void deleteBook(Librarian librarian, String bookName) {
        if(librarian == null) {
            System.out.println("unauthorized transaction");
            return;
        }
        libraryService.deleteBook(bookName);
    }

    public void updateBook(Librarian librarian, String bookName, String bookAuthor,int bookId) {
        if(librarian == null) {
            System.out.println("unauthorized transaction");
        }
        libraryService.updateBook(bookId,bookName,bookAuthor);
    }

    public void listBooks(Librarian librarian) {
        if(librarian == null) {
            System.out.println("unauthorized transaction");
        }
        libraryService.getAllBooks().forEach(System.out::println);
    }
}

