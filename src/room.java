public class room {
    int id;
    String type;        // AC or NON-AC
    double price;
    boolean isBooked;
    Customer customer;  // null if room is not booked

    room(int id, String type, double price) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.isBooked = false;
        this.customer = null; // no customer initially
    }
}
