package Myproject;
import java.util.Scanner;

class Book {
    String title;
    String author;
    boolean isAvailable;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }
}

public class LibraryManagement {
    static Book[] books = new Book[100];
    static int count = 0;

    public static void addBook(String title, String author) {
        books[count] = new Book(title, author);
        count++;
        System.out.println("Book added successfully.");
    }

    public static void displayBooks() {
        System.out.println("\n------ Library Books ------");
        for (int i = 0; i < count; i++) {
            System.out.println("Title: " + books[i].title + ", Author: " + books[i].author
                    + ", Available: " + books[i].isAvailable);
        }
    }

    public static void issueBook(String name) {
        for (int i = 0; i < count; i++) {
            if (books[i].title.equalsIgnoreCase(name) && books[i].isAvailable) {
                books[i].isAvailable = false;
                System.out.println("Book issued successfully.");
                return;
            }
        }
        System.out.println("Book not available.");
    }

    public static void returnBook(String name) {
        for (int i = 0; i < count; i++) {
            if (books[i].title.equalsIgnoreCase(name) && !books[i].isAvailable) {
                books[i].isAvailable = true;
                System.out.println("Book returned successfully.");
                return;
            }
        }
        System.out.println("Invalid return request.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n------ Library Menu ------");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String t = sc.nextLine();
                    System.out.print("Enter author name: ");
                    String a = sc.nextLine();
                    addBook(t, a);
                    break;

                case 2:
                    displayBooks();
                    break;

                case 3:
                    System.out.print("Enter book title to issue: ");
                    String issue = sc.nextLine();
                    issueBook(issue);
                    break;

                case 4:
                    System.out.print("Enter book title to return: ");
                    String ret = sc.nextLine();
                    returnBook(ret);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}