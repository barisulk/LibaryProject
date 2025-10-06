package model;

import java.util.ArrayList;
import java.util.List;

public class User extends Person {
    private int bookCredit = 5;
    private List<Book> borrowedBooks = new ArrayList<>();

    public User(String name, String surname, String email, String password) {
        super(name, surname, email, password);
        this.bookCredit = 5;
        this.borrowedBooks = new ArrayList<>();
    }

    public void rentBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }


}
