class Vehicle {

    // Static block
    static {
        System.out.println("1. Vehicle static block");
    }

    // Instance block
    {
        System.out.println("3. Vehicle instance block");
    }

    // Constructor
    Vehicle() {
        System.out.println("4. Vehicle constructor");
    }
}

class Car extends Vehicle {

    // Static block
    static {
        System.out.println("2. Car static block");
    }

    int seats = 4;

    // Instance block
    {
        System.out.println("5. Car instance block");
    }

    // Constructor
    Car() {
        System.out.println("6. Car constructor");
    }

    void display() {
        System.out.println("Number of seats: " + seats);
    }
}

class Q09_InitializationOrder {

    public static void main(String[] args) {

        System.out.println("Creating first car:");

        Car c1 = new Car();
        c1.display();

        System.out.println("\nCreating second car:");

        Car c2 = new Car();
        c2.display();
    }
}
