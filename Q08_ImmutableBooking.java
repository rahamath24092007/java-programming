import java.util.Arrays;

final class Q08_ImmutableBooking {

    private final String customerName;
    private final String roomName;
    private final String[] services;

    // Constructor
    Q08_ImmutableBooking(String customerName,
                         String roomName, String[] services) {

        this.customerName = customerName;
        this.roomName = roomName;

        // Defensive copy
        this.services = services.clone();
    }

    // Copy constructor
    Q08_ImmutableBooking(Q08_ImmutableBooking booking) {
        this(booking.customerName,
             booking.roomName,
             booking.services);
    }

    String getCustomerName() {
        return customerName;
    }

    String getRoomName() {
        return roomName;
    }

    // Return a copy of the array
    String[] getServices() {
        return services.clone();
    }

    void display() {
        System.out.println("Customer: " + customerName);
        System.out.println("Room: " + roomName);
        System.out.println("Services: " + Arrays.toString(services));
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        String[] services = {"WiFi", "Food", "Laundry"};

        Q08_ImmutableBooking booking =
            new Q08_ImmutableBooking("Arun", "Deluxe", services);

        // Change original array
        services[0] = "Changed";

        booking.display();

        // Change array returned by getter
        String[] copiedServices = booking.getServices();
        copiedServices[1] = "Changed Again";

        booking.display();

        // Create another booking using copy constructor
        Q08_ImmutableBooking booking2 =
            new Q08_ImmutableBooking(booking);

        booking2.display();
    }
}
