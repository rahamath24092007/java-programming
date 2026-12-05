class Q04_BitTricks {

    // Swap two numbers without a temporary variable
    static void swap(int a, int b) {
        System.out.println("Before swapping: a = " + a + ", b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After swapping: a = " + a + ", b = " + b);
    }

    // Check whether number is power of 2
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // Count set bits (1s) in an integer
    static int countSetBits(int n) {
        return Integer.bitCount(n);
    }

    // Divide by 4 using right shift
    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        swap(10, 20);

        int number = 16;

        System.out.println("Is 16 power of 2? " + isPowerOfTwo(number));

        int value = 15;

        System.out.println("Set bits in 15: " + countSetBits(value));

        System.out.println("20 divided by 4: " + divideBy4(20));
    }
}
