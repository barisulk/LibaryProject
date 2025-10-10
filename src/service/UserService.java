package service;

import model.Book;
import model.User;

public class UserService {
    private LibraryService libraryService;
    public UserService(LibraryService libraryService) {
        this.libraryService = libraryService;
    }


    public void rentBook(User user, String bookName) {
        Book book = libraryService.getBookByName(bookName);
        if (book != null && book.isAvailable()) {
            user.rentBook(book);
            book.setAvailable(false);
            System.out.println("Book Rent Successful");
        }
        else {
            System.out.println("Book Not Available");
        }
    }

    public void returnBook(User user, String bookName) {
        Book book = libraryService.getBookByName(bookName);
        if (book != null && !book.isAvailable()) {
            user.returnBook(book);
            book.setAvailable(true);
            System.out.println("Book Return Successful");
        }
        else {
            System.out.println("Book Not Found");
        }
    }

    public void searchBooks(String bookName) {
        Book found  = libraryService.getBookByName(bookName);
        if (found != null) {
            System.out.println(found);
        }
        else {
            System.out.println("Book Not Found");
        }

    }
}
