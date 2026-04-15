import java.util.Scanner;

abstract class Library 
{
    String bookName;
    int bookNum;
    String author;
    int pages; // Changed to lowercase for standard naming conventions
    boolean isAvailable = true;

    Library(String a, int b, String c, int d) {
        this.bookName = a;
        this.bookNum = b;
        this.author = c;
        this.pages = d;
    }
}

// Concrete class extending the abstract Library class
class Book extends Library {
    Book(String name, int num, String auth, int pages) {
        super(name, num, auth, pages);
    }

    void display() {
        System.out.println("\n--- Book Details ---");
        System.out.println("Name: " + bookName);
        System.out.println("No: " + bookNum);
        System.out.println("By: " + author);
        System.out.println("Pages: " + pages);
    }
}

public class Solution 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Book Number: ");
        int num = sc.nextInt();
        sc.nextLine(); // Consumes the leftover newline character

        System.out.print("Enter Author Name: ");
        String auth = sc.nextLine();

        System.out.print("Enter No of Pages: ");
        int pages = sc.nextInt();

        // Object creation and method call
        Book b = new Book(name, num, auth, pages);
        b.display();

        sc.close();
    }
}