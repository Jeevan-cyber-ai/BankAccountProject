
import java.util.*;

public class BankAccount_v1 {
    
    private double balance=0;
    public void deposit(double amount) {
        balance+=amount;
       System.out.println(balance);
    }
    public static void main(String[] args) {
        BankAccount_v1 account = new BankAccount_v1();
        account.deposit(1000);
    }
}
