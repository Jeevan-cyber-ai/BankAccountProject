import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class BankAccount_v3{
      private double balance=0;
      public int i=0;
      public String[] date = new String[10];
      public double[] amount = new double[10];
      public double[] bal = new double[10];
     
    public void deposit(double amount) {
        this.amount[i] = amount;
        this.balance+=amount;
        this.bal[i] = balance;
        this.date[i++] = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
      
    }
    public void withdraw(int amount) {
        this.amount[i] = -amount;
        this.balance -= amount;
        this.bal[i] = balance;
        this.date[i++] = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

    }
    public void printStatement(){
        System.out.println("Date       || Amount || Balance");
        for (int j = 0; j < i; j++) {
            System.out.printf("%s || %.2f || %.2f%n", date[j], amount[j], bal[j]);
        }
    }


    public static void main(String[] args) {
        BankAccount_v3 account = new BankAccount_v3();
        account.deposit(1000);
        account.withdraw(500);
        account.printStatement();
    }
}
