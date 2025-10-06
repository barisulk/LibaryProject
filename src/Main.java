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

        // Basit bir kütüphaneci tanımlayalım
        librarians.add(new Librarian("admin", "admin", "lib@kutu.com", "1234"));

        while (true) {
            System.out.println("\n=== KÜTÜPHANE OTOMASYON SİSTEMİ ===");
            System.out.println("1- Kullanıcı Girişi");
            System.out.println("2- Kütüphaneci Girişi");
            System.out.println("3- Kullanıcı Kayıt Ol");
            System.out.println("0- Çıkış");
            System.out.print("Seçiminiz: ");
            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1 -> {
                    System.out.print("E-posta: ");
                    String email = scanner.nextLine();
                    System.out.print("Şifre: ");
                    String password = scanner.nextLine();

                    Optional<User> girisYapan = users.stream()
                            .filter(u -> u.getEmail().equals(email) && u.getPassword().equals(password))
                            .findFirst();

                    if (girisYapan.isPresent()) {
                        userMenu(scanner, girisYapan.get(), userService);
                    } else {
                        System.out.println("Kullanıcı bulunamadı.");
                    }
                }

                case 2 -> {
                    System.out.print("E-posta: ");
                    String email = scanner.nextLine();
                    System.out.print("Şifre: ");
                    String password = scanner.nextLine();

                    Optional<Librarian> girisYapan = librarians.stream()
                            .filter(l -> l.getEmail().equals(email) && l.getPassword().equals(password))
                            .findFirst();

                    if (girisYapan.isPresent()) {
                        librarianMenu(scanner, girisYapan.get(), librarianService);
                    } else {
                        System.out.println("Kütüphaneci bulunamadı.");
                    }
                }

                case 3 -> {
                    System.out.print("Ad: ");
                    String ad = scanner.nextLine();
                    System.out.print("Soyad: ");
                    String soyad = scanner.nextLine();
                    System.out.print("E-posta: ");
                    String email = scanner.nextLine();
                    System.out.print("Şifre: ");
                    String sifre = scanner.nextLine();

                    users.add(new User(ad, soyad, email, sifre));
                    System.out.println("Kayıt başarılı.");
                }

                case 0 -> {
                    System.out.println("Çıkılıyor...");
                    return;
                }

                default -> System.out.println("Geçersiz seçim.");
            }
        }
    }

    // Kullanıcı işlemleri menüsü
    private static void userMenu(Scanner scanner, User user, UserService userService) {
        while (true) {
            System.out.println("\n-- Kullanıcı Paneli --");
            System.out.println("1- Kitap Ara");
            System.out.println("2- Kitap Al");
            System.out.println("3- Kitap İade Et");
            System.out.println("4- Ödünç Aldıklarımı Görüntüle");
            System.out.println("0- Geri Dön");
            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1 -> {
                    System.out.print("Kitap başlığı: ");
                    String title = scanner.nextLine();
                    userService.searchBooks(title);
                }
                case 2 -> {
                    System.out.print("Alınacak kitap ID: ");
                    String bookName = scanner.nextLine();
                    userService.rentBook(user, bookName);
                }
                case 3 -> {
                    System.out.print("İade edilecek kitap ID: ");
                    String bookName = scanner.nextLine();
                    userService.returnBook(user, bookName);
                }
                case 4 -> {
                    System.out.println("-- Ödünç Aldıkların --");
                    user.getBorrowedBooks().forEach(System.out::println);
                }
                case 0 -> { return; }
                default -> System.out.println("Geçersiz seçim.");
            }
        }
    }

    // Kütüphaneci işlemleri menüsü
    private static void librarianMenu(Scanner scanner, Librarian librarian, LibrarianService librarianService) {
        while (true) {
            System.out.println("\n-- Kütüphaneci Paneli --");
            System.out.println("1- Kitap Ekle");
            System.out.println("2- Kitap Sil");
            System.out.println("3- Kitap Güncelle");
            System.out.println("4- Tüm Kitapları Listele");
            System.out.println("0- Geri Dön");
            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1 -> {
                    System.out.print("Başlık: ");
                    String title = scanner.nextLine();
                    System.out.print("Yazar: ");
                    String author = scanner.nextLine();
                    librarianService.addBook(librarian, title, author);
                }
                case 2 -> {
                    System.out.print("Silinecek kitap ID: ");
                    String bookName = scanner.nextLine();
                    librarianService.deleteBook(librarian, bookName);
                }
                case 3 -> {
                    System.out.print("Güncellenecek kitap ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Yeni başlık: ");
                    String title = scanner.nextLine();
                    System.out.print("Yeni yazar: ");
                    String author = scanner.nextLine();
                    librarianService.updateBook(librarian,title, author,id);
                }
                case 4 -> librarianService.listBooks(librarian);
                case 0 -> { return; }
                default -> System.out.println("Geçersiz seçim.");
            }
        }
    }
}
