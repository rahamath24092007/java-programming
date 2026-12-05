class Q03_OverflowDetector {

    // Add two integers safely
    static long add(int a, int b) {
        return (long) a + b;
    }

    // Multiply two integers safely
    static long multiply(int a, int b) {
        return (long) a * b;
    }

    // Convert integer into byte safely
    static byte toByte(int value) {
        if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
            throw new ArithmeticException("Byte overflow detected!");
        }

        return (byte) value;
    }

    public static void main(String[] args) {

        int a = 100000;
        int b = 200000;

        System.out.println("Addition: " + add(a, b));
        System.out.println("Multiplication: " + multiply(a, b));

        try {
            System.out.println("Byte value: " + toByte(200));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
