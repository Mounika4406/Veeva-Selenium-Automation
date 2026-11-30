import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q3_Day2 {
  private static class BankAccount {
    private final String accountNumber;
    private double balance;

    BankAccount(double balance) {
      this.accountNumber = "Not provided by input";
      this.balance = balance;
    }

    boolean deposit(double amount) {
      if (amount <= 0) return false;
      balance += amount;
      return true;
    }

    boolean withdraw(double amount) {
      if (amount <= 0 || amount > balance) return false;
      balance -= amount;
      return true;
    }

    double getBalance() {
      return balance;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    BankAccount account = new BankAccount(sc.nextDouble());
    int q = sc.nextInt();
    for (int i = 0; i < q; i++) {
      String op = sc.next();
      double amount = sc.nextDouble();
      boolean accepted = op.equals("D") ? account.deposit(amount) : account.withdraw(amount);
      if (accepted) System.out.printf(Locale.US, "%.2f%n", account.getBalance());
      else System.out.println("Invalid Transaction");
    }
  }
}
