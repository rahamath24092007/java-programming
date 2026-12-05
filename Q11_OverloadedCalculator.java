class Q11_OverloadedCalculator {

    // Add two integers
    static int add(int a, int b) {
        return a + b;
    }

    // Add three integers
    static int add(int a, int b, int c) {
        return a + b + c;
    }

    // Add two double values
    static double add(double a, double b) {
        return a + b;
    }

    // Add any number of integers
    static int add(int... numbers) {
        int sum = 0;

        for (int n : numbers) {
            sum += n;
        }

        return sum;
    }

    public static void main(String[] args) {

        System.out.println("Two integers: " + add(5, 10));

        System.out.println("Three integers: " + add(5, 10, 15));

        System.out.println("Two doubles: " + add(5.5, 10.5));

        System.out.println("Variable arguments: " + add(1, 2, 3, 4));

        System.out.println("No arguments: " + add());
    }
}
