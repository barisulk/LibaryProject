import model.*;
import service.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LibraryService libraryService = new LibraryService();
        UserService userService = new UserService(libraryService);
        LibrarianService librarianService = new LibrarianService(libraryService);

        List<User> users = new ArrayList<>();
        List<Librarian> librarians = new ArrayList<>();

        //Libarian User
        librarians.add(new Librarian("admin", "admin", "lib@kutu.com", "1234"));

        while (true) {
            System.out.println("\n=== Libary  System ===");
            System.out.println("1- User Login");
            System.out.println("2- Libarian Login");
            System.out.println("3- User Register");
            System.out.println("0- Exit");
            System.out.print("input: ");
            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1 -> {
                    System.out.print("email: ");
                    String email = scanner.nextLine();
                    System.out.print("password: ");
                    String password = scanner.nextLine();

                    Optional<User> girisYapan = users.stream()
                            .filter(u -> u.getEmail().equals(email) && u.getPassword().equals(password))
                            .findFirst();

                    if (girisYapan.isPresent()) {
                        userMenu(scanner, girisYapan.get(), userService);
                    } else {
                        System.out.println("User Not Found.");
                    }
                }

                case 2 -> {
                    System.out.print("email: ");
                    String email = scanner.nextLine();
                    System.out.print("password: ");
                    String password = scanner.nextLine();

                    Optional<Librarian> girisYapan = librarians.stream()
                            .filter(l -> l.getEmail().equals(email) && l.getPassword().equals(password))
                            .findFirst();

                    if (girisYapan.isPresent()) {
                        librarianMenu(scanner, girisYapan.get(), librarianService);
                    } else {
                        System.out.println("Libarian Not bulunamadı.");
                    }
                }

                case 3 -> {
                    System.out.print("Name: ");
                    String ad = scanner.nextLine();
                    System.out.print("Surname: ");
                    String soyad = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Password: ");
                    String sifre = scanner.nextLine();

                    users.add(new User(ad, soyad, email, sifre));
                    System.out.println("Register is successful.");
                }

                case 0 -> {
                    System.out.println("Log out is successful...");
                    return;
                }

                default -> System.out.println("Invalid choice.");
            }
        }
    }

    // Kullanıcı işlemleri menüsü
    private static void userMenu(Scanner scanner, User user, UserService userService) {
        while (true) {
            System.out.println("\n-- User Panel --");
            System.out.println("1- Search Book");
            System.out.println("2- Rent Book");
            System.out.println("3- Return Book");
            System.out.println("4- View Books");
            System.out.println("0- Return");
            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1 -> {
                    System.out.print("Book Title: ");
                    String title = scanner.nextLine();
                    userService.searchBooks(title);
                }
                case 2 -> {
                    System.out.print("Book Title: ");
                    String bookName = scanner.nextLine();
                    userService.rentBook(user, bookName);
                }
                case 3 -> {
                    System.out.print("Book Title: ");
                    String bookName = scanner.nextLine();
                    userService.returnBook(user, bookName);
                }
                case 4 -> {
                    System.out.println("-- Borrowed Books --");
                    user.getBorrowedBooks().forEach(System.out::println);
                }
                case 0 -> { return; }
                default -> System.out.println("Invalid Choice.");
            }
        }
    }

    // Kütüphaneci işlemleri menüsü
    private static void librarianMenu(Scanner scanner, Librarian librarian, LibrarianService librarianService) {
        while (true) {
            System.out.println("\n-- Librarian Panel --");
            System.out.println("1- Add Book");
            System.out.println("2- Delete Book");
            System.out.println("3- Upate Book");
            System.out.println("4- View All Books");
            System.out.println("0- Return");
            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1 -> {
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Author: ");
                    String author = scanner.nextLine();
                    librarianService.addBook(librarian, title, author);
                }
                case 2 -> {
                    System.out.print("Book Name: ");
                    String bookName = scanner.nextLine();
                    librarianService.deleteBook(librarian, bookName);
                }
                case 3 -> {
                    System.out.print("Book Name: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New Title: ");
                    String title = scanner.nextLine();
                    System.out.print("New Author: ");
                    String author = scanner.nextLine();
                    librarianService.updateBook(librarian,title, author,id);
                }
                case 4 -> librarianService.listBooks(librarian);
                case 0 -> { return; }
                default -> System.out.println("Invalid Choice.");
            }
        }
    }
}
