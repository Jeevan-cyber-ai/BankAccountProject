import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

interface BankAccount {
    void deposit(double amount);
    void withdraw(double amount);
    void printStatement();
}
class Transaction {
    String date;
    double amount;
    double balance;

    public Transaction(String date, double amount, double balance) {
        this.date = date;
        this.amount = amount;
        this.balance = balance;
    }
}


public class BankAccount_v5 implements BankAccount{

    private double balance = 0;
    private List<Transaction> transactions = new ArrayList<>();
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Deposit method
    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction(LocalDate.now().format(formatter), amount, balance));
    }

    // Withdraw method
    public void withdraw(double amount) {
        balance -= amount;
        transactions.add(new Transaction(LocalDate.now().format(formatter), -amount, balance));
    }

    // Print statement
    public void printStatement() {
        System.out.println("Date       || Amount || Balance");
        
        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            System.out.printf("%s || %.2f || %.2f%n", t.date, t.amount, t.balance);
        }
    }
    public static void main(String[] args) {
        BankAccount_v5 account = new BankAccount_v5();
        account.deposit(1000);
        account.deposit(2000);
        account.withdraw(500);
        account.printStatement();
    }
}
