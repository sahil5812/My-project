import java.util.ArrayList;
import java.util.Scanner;

public class Phone {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<contact> contacts = new ArrayList<contact>();

    public static void main(String[] args){
        boolean isRunning = true;
        while(isRunning){

            System.out.println("1.Add Contact ");
            System.out.println("2.View All Contacts");
            System.out.println("3.Search Contact");
            System.out.println("4.Delete Contact");
            System.out.println("5.Update Contact");
            System.out.println("6.Exit");
            int choice;
            System.out.println("Choice option: ");
            choice = sc.nextInt();

            switch (choice){
                case 1 ->addContact();
                case 2 ->viewContact();
                case 3 ->searchContact();
                case 4 ->deleteContact();
                case 5 ->updateContact();
                case 6 ->{
                    System.out.println("Exiting..");
                    isRunning = false;
                }
                default -> System.out.println("Invalid choice");
            }


        }

    }
    static void addContact() {
        System.out.println("Enter id: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Enter number: ");
        String phone = sc.next();

        System.out.println("Enter email id: ");
        String email = sc.next();

        contacts.add(new contact(id, name, phone, email));

        System.out.println("Contact added successfully!");
    }

    static void viewContact() {

        if (contacts.isEmpty()) {
            System.out.println("Contact list is empty.");
            return;
        }

        System.out.println("\nAll Contacts:");
        for (contact c : contacts) {
            System.out.println(
                    "ID: " + c.id +
                            " | Name: " + c.name +
                            " | Email: " + c.email +
                            " | Phone: " + c.phone
            );
        }
    }
    static void searchContact() {
        System.out.print("Enter id: ");
        int id = sc.nextInt();

        for (contact c : contacts) {
            if (c.id == id) {
                System.out.println("ID: " + c.id +
                        " | Name: " + c.name +
                        " | Email: " + c.email +
                        " | Phone: " + c.phone);
                return;
            }
        }

        System.out.println("No ID found!");
    }

    static void deleteContact() {
        System.out.print("Enter id to delete: ");
        int id = sc.nextInt();

        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).id == id) {
                contacts.remove(i);
                System.out.println("Contact deleted successfully!");
                return;
            }
        }

        System.out.println("Contact not found");
    }
        static void updateContact(){
            System.out.println("Enter contact id to update:");
            int id = sc.nextInt();
            sc.nextLine();
        for (contact c: contacts){
           if (c.id == id){
               System.out.println("What do you want to update?");
               System.out.println("1. Update ID");
               System.out.println("2. Update Name");
               System.out.println("3. Update Number");
               System.out.println("4. Update Email");
               System.out.print("Enter choice: ");
               int choice = sc.nextInt();
               sc.nextLine();
            switch (choice){
                case 1 -> {
                    System.out.println("Enter new id: ");
                    c.id = sc.nextInt();
                    System.out.println("ID updated successfully");
                    }
                    case  2 -> {
                        System.out.println("Enter new name: ");
                        c.name = sc.nextLine();
                        System.out.println("Name updated successfully");
                    }
                    case 3 ->{
                        System.out.println("Enter new number: ");
                        c.phone = sc.nextLine();
                        System.out.println("Number updated successfully");
                    }
                    case 4 -> {
                        System.out.println("Enter new email: ");
                        c.email = sc.nextLine();
                        System.out.println("Email updated successfully");
                    }
                default -> System.out.println("Invalid choice!");
                }
               return;
            }
        }
            System.out.println("Contact not found");
        }

}

