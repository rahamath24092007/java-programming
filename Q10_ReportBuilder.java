class Q10_ReportBuilder {

    String title;
    String content;
    String footer;

    // Default constructor
    Q10_ReportBuilder() {
        this("Student Report", "No content", "End of Report");
    }

    // Constructor with title
    Q10_ReportBuilder(String title) {
        this(title, "No content", "End of Report");
    }

    // Constructor with all details
    Q10_ReportBuilder(String title, String content, String footer) {
        this.title = title;
        this.content = content;
        this.footer = footer;
    }

    // Factory method 1
    static Q10_ReportBuilder createStudentReport() {
        return new Q10_ReportBuilder(
            "Student Report", "Student marks: 90", "Thank You");
    }

    // Factory method 2
    static Q10_ReportBuilder createEmployeeReport() {
        return new Q10_ReportBuilder(
            "Employee Report", "Employee salary: 30000", "Completed");
    }

    // Display report
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Content: " + content);
        System.out.println("Footer: " + footer);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        Q10_ReportBuilder r1 = new Q10_ReportBuilder();

        Q10_ReportBuilder r2 =
            new Q10_ReportBuilder("College Report");

        Q10_ReportBuilder r3 =
            new Q10_ReportBuilder(
                "Project Report", "Java Project", "Submitted");

        Q10_ReportBuilder r4 =
            createStudentReport();

        Q10_ReportBuilder r5 =
            createEmployeeReport();

        r1.display();
        r2.display();
        r3.display();
        r4.display();
        r5.display();
    }
}