class Q06_GradeProcessor {

    static double calculateAverage(int m1, int m2, int m3) {
        return (m1 + m2 + m3) / 3.0;
    }

    static char calculateGrade(double average) {
        if (average >= 90) {
            return 'A';
        } else if (average >= 75) {
            return 'B';
        } else if (average >= 60) {
            return 'C';
        } else if (average >= 50) {
            return 'D';
        } else {
            return 'F';
        }
    }

    static boolean isPass(int m1, int m2, int m3) {
        return m1 >= 35 && m2 >= 35 && m3 >= 35;
    }

    public static void main(String[] args) {

        int m1 = 90;
        int m2 = 85;
        int m3 = 95;

        double average = calculateAverage(m1, m2, m3);
        char grade = calculateGrade(average);
        boolean pass = isPass(m1, m2, m3);

        System.out.println("Mark 1: " + m1);
        System.out.println("Mark 2: " + m2);
        System.out.println("Mark 3: " + m3);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + (pass ? "PASS" : "FAIL"));
    }
}