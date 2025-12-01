import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    static ArrayList<Books> book = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String [] args){
        boolean isRunning = true;
/*
        1. Add Book
        2. Issue Book
        3. Return Book
        4. View All Books
        5. View Available Books
        6. Exit
*/
        while(isRunning){
            System.out.println("1.Add Book");
            System.out.println("2.Issue Book");
            System.out.println("3.Return Book");
            System.out.println("4.View all Book");
            System.out.println("5.View available Book");
            System.out.println("6.Exit");
            int choice = sc.nextInt();
            System.out.println();
            switch(choice){
                case 1 -> addBook();
                case 2 -> isIssued();
                case 3 -> returnBook();
                case 4 -> displayBook() ;
                case 5 -> viewAvailableBooks();
                default ->
                isRunning = false;
            }
        }
        System.out.println("Thanks for coming!");

    }

    static void addBook(){
        System.out.println("Enter Book Id: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Book name: ");
        String name =  sc.nextLine();
        System.out.println("Enter author name: ");
        String author = sc.nextLine();
        book.add(new Books(id,name,author));
        System.out.println("Book added successfully!");
    }
    static void isIssued() {
        System.out.print("Enter book id: ");
        int id = sc.nextInt();

        for (Books b : book) {
            if (b.id == id) {
                if (!b.isIssued) {
                    b.isIssued = true;
                    System.out.println("Book issued successfully!");
                } else {
                    System.out.println("Book is already issued!");
                }
                return;
            }
        }
        System.out.println("Book not found");
    }

    static void returnBook(){

        System.out.println("Enter book id to return: ");
        int id = sc.nextInt();
        for (Books b :book){
            if (b.id == id){
               if (b.isIssued)
                   b.isIssued = false;
                System.out.println("return book successfully!");
            }else {
                System.out.println("Book was not issued");
            }
            return;
        }
        System.out.println("Book not found");
    }
    static void displayBook() {

        if (book.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("All Books:\n");

        for (Books b : book) {
            System.out.println(
                    "ID: " + b.id +
                            " | Name: " + b.name +
                            " | Author: " + b.author +
                            " | Status: " + (b.isIssued ? "Issued" : "Available")
            );
        }
    }
    static void viewAvailableBooks() {

        boolean found = false;

        System.out.println("\nAvailable Books:\n");

        for (Books b : book) {
            if (!b.isIssued) {    // book is NOT issued → available
                System.out.println(
                        "ID: " + b.id +
                                " | Name: " + b.name +
                                " | Author: " + b.author +
                                " | Status: Available"
                );
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available books.");
        }
    }




}
