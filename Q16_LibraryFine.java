class Book {

    int bookId;
    String bookName;

    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
    }
}

class Member {

    String memberName;

    Member(String memberName) {
        this.memberName = memberName;
    }

    // Borrow one book
    void borrow(Book book) {
        System.out.println(memberName + " borrowed: " + book.bookName);
    }

    // Borrow book for a specific number of days
    void borrow(Book book, int days) {
        System.out.println(memberName + " borrowed: " +
                book.bookName + " for " + days + " days");
    }

    // Borrow multiple books
    void borrow(Book... books) {
        System.out.println(memberName + " borrowed multiple books:");

        for (Book book : books) {
            System.out.println(book.bookName);
        }
    }

    // Calculate fine using milliseconds
    long calculateFine(long milliseconds) {

        long oneDay = 24L * 60 * 60 * 1000;

        long days = (milliseconds + oneDay - 1) / oneDay;

        return days * 500; // Rs. 5 per day in paise
    }

    // Display fine in rupees
    void displayFine(long milliseconds) {

        long fine = calculateFine(milliseconds);

        System.out.printf("Fine: Rs. %.2f%n", fine / 100.0);
    }
}

class Q16_LibraryFine {

    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Programming");
        Book b2 = new Book(102, "Python Programming");
        Book b3 = new Book(103, "Database Management");

        Member member = new Member("Arun");

        member.borrow(b1);

        member.borrow(b2, 7);

        member.borrow(b1, b2, b3);

        // Fine for 3 days late
        long lateTime = 3L * 24 * 60 * 60 * 1000;

        member.displayFine(lateTime);
    }
}
