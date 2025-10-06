package service;

import model.Book;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private List<Book> books = new ArrayList<>();
    private int nextId;

    public void addBook(String bookName, String bookAuthor) {
       if(bookName.isEmpty() || bookAuthor.isEmpty()) {
           System.out.println("Book name or author is empty");
           return;
       }
       if(this.books.contains(bookName)) {
           System.out.println("Book already exists");
       }
       books.add(new Book(nextId++,bookName,bookAuthor));
       System.out.println("Book added");
    }

    public void deleteBook(String bookName) {
        if(bookName.isEmpty()) {
            System.out.println("Book name is empty");
        }
        if(this.books.contains(bookName)) {
            books.remove(bookName);
            System.out.println("Book has been deleted");
        }
    }

    public void updateBook(int id,String newbookName, String newAuthor){
        for(Book book:books) {
            if(book.getBookId()==id) {
                book.setBookName(newbookName);
                book.setBookAuthor(newAuthor);
                System.out.println("Book updated");
            }
        }
    }

    public Book getBookById(int id) {
       for(Book book:books) {
           if(book.getBookId()==id) {
               return book;
           }
       }
       return null;
    }

    public Book getBookByName(String bookName) {
        for(Book book:books) {
            if(book.getBookName().equals(bookName)) {
                return book;
            }
        }
        return null;
    }

    public List<Book> getAllBooks() {
        return books;
    }
}
