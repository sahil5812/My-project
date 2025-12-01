import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class hotel_managment {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<room>rooms = new ArrayList<>();
    public static void main(String[] args){
        boolean isRunning = true;
        while(isRunning){
            System.out.println("1. Add Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. View Available Rooms");
            System.out.println("4. Book Room");
            System.out.println("5. Checkout Room");
            System.out.println("6. Exit");
            System.out.println("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice){
                    case 1 -> addRoom();
                    case 2 -> viewAllRoom();
                    case 3 -> viewAllAvailRoom();
                    case 4 -> bookRoom();
                    case 5 -> checkOutRoom();
                default ->
                    isRunning = false;
            }

        }
        System.out.println("Exiting...");

    }
    static void addRoom() {
        System.out.print("Enter room ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter room type (AC / NON-AC): ");
        String type = sc.nextLine().trim().toUpperCase();

        double price;

        if (type.equals("AC")) {
            price = 5000;
        } else if (type.equals("NON-AC")) {
            price = 3000;
        } else {
            System.out.println("Invalid room type!");
            return;
        }

        rooms.add(new room(id, type, price));
        System.out.println("Room added successfully!");
    }
    static void viewAllRoom(){

            if (rooms.isEmpty()){
                System.out.println("No room found!");
                return;
            }
        for (room r : rooms){
                System.out.println("ID "+r.id+
                        "|Type "+r.type+
                        "|Price "+r.price
                        );

        }
    }
    static void viewAllAvailRoom() {

        if (rooms.isEmpty()) {
            System.out.println("No rooms added yet!");
            return;
        }

        boolean found = false;

        System.out.println("\nAvailable Rooms:");
        for (room r : rooms) {
            if (!r.isBooked) {
                System.out.println("ID: " + r.id +
                        " | Type: " + r.type +
                        " | Price: " + r.price +
                        " | Status: Available");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available rooms!");
        }
    }
    static void bookRoom() {

        System.out.print("Enter room id to book: ");
        int id = sc.nextInt();
        sc.nextLine();  // clear buffer

        for (room r : rooms) {

            if (r.id == id) {

                if (r.isBooked) {
                    System.out.println("Room already booked!");
                    return;
                }

                System.out.print("Enter customer name: ");
                String name = sc.nextLine();

                System.out.print("Enter phone number: ");
                String phone = sc.nextLine();

                System.out.print("Enter duration (days): ");
                double duration = sc.nextInt();

                double bill = r.price * duration;

                r.customer = new Customer(name, phone, duration, bill);
                r.isBooked = true;

                System.out.println("\nRoom booked successfully!");
                System.out.println("Customer Name: " + name);
                System.out.println("Total Bill: " + bill);

                return;
            }
        }

        System.out.println("Room not found!");
    }

    static void checkOutRoom() {
        System.out.print("Enter room id to checkout: ");
        int id = sc.nextInt();

        for (room r : rooms) {
            if (r.id == id) {

                if (!r.isBooked) {
                    System.out.println("Room is already available. No checkout needed.");
                    return;
                }

                // Customer details
                System.out.println("\n--- Checkout Details ---");
                System.out.println("Customer Name: " + r.customer.name);
                System.out.println("Phone Number: " + r.customer.phone);
                System.out.println("Stayed (days): " + r.customer.duration);

                double totalBill = r.price * r.customer.duration;
                System.out.println("Total Bill: " + totalBill);

                // Free the room
                r.isBooked = false;
                r.customer = null;

                System.out.println("Checkout successful! Room is now available.");
                return;
            }
        }

        System.out.println("Room not found!");
    }


}
