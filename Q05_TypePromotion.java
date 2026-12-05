class Q05_TypePromotion {

    public static void main(String[] args) {

        byte a = 10;
        byte b = 20;

        // Byte values are promoted to int
        var result1 = a + b;

        short s = 100;
        int i = 200;

        // Result type is int
        var result2 = s + i;

        int x = 10;
        double y = 2.5;

        // Result type is double
        var result3 = x + y;

        float f = 5.5f;
        long l = 10;

        // Result type is float
        var result4 = f + l;

        // Compound assignment converts result back to int
        int number = 10;
        number *= 2.5;

        // Display values and actual types
        System.out.println("Result 1: " + result1 +
                " | Type: " + ((Object) result1).getClass().getSimpleName());

        System.out.println("Result 2: " + result2 +
                " | Type: " + ((Object) result2).getClass().getSimpleName());

        System.out.println("Result 3: " + result3 +
                " | Type: " + ((Object) result3).getClass().getSimpleName());

        System.out.println("Result 4: " + result4 +
                " | Type: " + ((Object) result4).getClass().getSimpleName());

        System.out.println("Compound Assignment: " + number +
                " | Type: " + ((Object) number).getClass().getSimpleName());
    }
}