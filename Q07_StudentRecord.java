class Q07_StudentRecord {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    // Constructor 1: Roll number and name
    Q07_StudentRecord(int rollNo, String name) {
        this(rollNo, name, "Not Assigned", 0.0, "Not Assigned");
    }

    // Constructor 2: Roll number, name and course
    Q07_StudentRecord(int rollNo, String name, String course) {
        this(rollNo, name, course, 0.0, "Not Assigned");
    }

    // Constructor 3: Roll number, name, course and fees
    Q07_StudentRecord(int rollNo, String name,
                      String course, double fees) {
        this(rollNo, name, course, fees, name.toLowerCase().replace(" ", "") + "@college.com");
    }

    // Constructor 4: All five details
    Q07_StudentRecord(int rollNo, String name,
                      String course, double fees, String email) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // Copy constructor
    Q07_StudentRecord(Q07_StudentRecord student) {
        this(student.rollNo, student.name, student.course,
             student.fees, student.email);
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);
        System.out.println("-------------------");
    }

    public static void main(String[] args) {

        Q07_StudentRecord s1 =
            new Q07_StudentRecord(101, "Arun");

        Q07_StudentRecord s2 =
            new Q07_StudentRecord(102, "Priya", "IT");

        Q07_StudentRecord s3 =
            new Q07_StudentRecord(103, "Kumar", "CSE", 50000);

        Q07_StudentRecord s4 =
            new Q07_StudentRecord(104, "Divya", "ECE", 45000,
                                  "divya@college.com");

        Q07_StudentRecord s5 =
            new Q07_StudentRecord(s4);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();
    }
}
