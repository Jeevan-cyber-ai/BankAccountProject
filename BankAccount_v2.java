import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class BankAccount_v2 {
      private double balance=0;
    public void deposit(double amount) {
        balance+=amount;
       System.out.println(balance);
    }
    public void withdraw(int amount) {
        balance -= amount;
        System.out.println(balance);
     
    }
    public static void main(String[] args) {
        BankAccount_v2 account = new BankAccount_v2();
        account.deposit(1000);
        account.withdraw(500);
    }
}
