import java.util.ArrayList;

class Q13_BankingTransactions {

    double balance;
    ArrayList<String> transactionLog = new ArrayList<>();

    Q13_BankingTransactions(double balance) {
        this.balance = balance;
    }

    // Deposit money
    void deposit(double amount) {
        deposit(amount, "Cash Deposit");
    }

    void deposit(double amount, String description) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }

        balance += amount;

        String message = description + ": Rs. " + amount;
        transactionLog.add(message);

        System.out.println(message);
    }

    // Withdraw money
    void withdraw(double amount) {
        withdraw(amount, "Cash Withdrawal");
    }

    void withdraw(double amount, String description) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Invalid withdrawal");
            return;
        }

        balance -= amount;

        String message = description + ": Rs. " + amount;
        transactionLog.add(message);

        System.out.println(message);
    }

    // Transfer money
    void transfer(double amount, Q13_BankingTransactions receiver) {
        transfer(amount, receiver, "Bank Transfer");
    }

    void transfer(double amount,
                  Q13_BankingTransactions receiver,
                  String description) {

        if (amount <= 0 || amount > balance) {
            System.out.println("Transfer failed");
            return;
        }

        balance -= amount;
        receiver.balance += amount;

        String message = description + ": Rs. " + amount;
        transactionLog.add(message);
        receiver.transactionLog.add("Received: Rs. " + amount);

        System.out.println(message);
    }

    void display() {
        System.out.println("Balance: Rs. " + balance);

        System.out.println("Transaction History:");

        for (String log : transactionLog) {
            System.out.println(log);
        }

        System.out.println("--------------------");
    }

    public static void main(String[] args) {

        Q13_BankingTransactions account1 =
            new Q13_BankingTransactions(5000);

        Q13_BankingTransactions account2 =
            new Q13_BankingTransactions(2000);

        account1.deposit(1000);
        account1.deposit(500, "Online Deposit");

        account1.withdraw(1000);
        account1.withdraw(500, "ATM Withdrawal");

        account1.transfer(1000, account2);

        System.out.println("\nAccount 1:");
        account1.display();

        System.out.println("Account 2:");
        account2.display();
    }
}
