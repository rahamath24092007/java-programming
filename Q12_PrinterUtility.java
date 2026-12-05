class Q12_PrinterUtility {

    // Print integer
    void print(int value) {
        System.out.println("Integer: " + value);
    }

    // Print double
    void print(double value) {
        System.out.println("Double: " + value);
    }

    // Print string
    void print(String value) {
        System.out.println("String: " + value);
    }

    // Print any object
    void print(Object value) {
        System.out.println("Object: " + value);
    }

    // Print multiple strings
    void print(String... values) {
        System.out.print("Multiple Strings: ");

        for (String value : values) {
            System.out.print(value + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Q12_PrinterUtility p = new Q12_PrinterUtility();

        p.print(100);
        p.print(25.5);
        p.print("Hello Java");

        Integer number = 50;
        p.print(number);

        Character letter = 'A';
        p.print(letter);

        p.print("Java", "Python", "C++");

        p.print((String) null);
    }
}