public class BankAccount {
    int accountNumber;
    String holderName;
    double balance;
    double interestRate;
    double minimumBalance;

    // Parameterized Constructor
    BankAccount(int accountNumber, String holderName, double balance,
                double interestRate, double minimumBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Copy Constructor
    BankAccount(BankAccount account) {
        this.accountNumber = account.accountNumber;
        this.holderName = account.holderName;
        this.balance = account.balance;
        this.interestRate = account.interestRate;
        this.minimumBalance = account.minimumBalance;
    }

    // Withdraw Method
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Withdrawal Rejected!");
            System.out.println("Minimum balance must be maintained.");
        }
    }

    // Credit Interest
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest Credited: " + interest);
    }

    // Display Details
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: " + minimumBalance);
    }

    public static void main(String[] args) {

        // Original Account
        BankAccount b1 = new BankAccount(101, "Ravi", 10000, 5, 2000);

        // Duplicate Account
        BankAccount b2 = new BankAccount(b1);

        System.out.println("Savings Account Details:");
        b2.display();

        System.out.println("--------------------------");

        // Successful Withdrawal
        System.out.println("First Withdrawal:");
        b2.withdraw(3000);
        System.out.println("Current Balance: " + b2.balance);

        System.out.println("--------------------------");

        // Rejected Withdrawal
        System.out.println("Second Withdrawal:");
        b2.withdraw(6000);
        System.out.println("Current Balance: " + b2.balance);

        System.out.println("--------------------------");

        // Credit Interest
        System.out.println("After Interest:");
        b2.creditInterest();
        b2.display();

        System.out.println("--------------------------");
    }
}