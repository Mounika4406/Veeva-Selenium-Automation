import java.util.*;

public class Q4_Day4 {
  private static class InsufficientFundsException extends Exception {}

  private static class BankAccount {
    private double balance;

    BankAccount(double balance) {
      this.balance = balance;
    }

    void withdraw(double amount) throws InsufficientFundsException {
      if (amount > balance) throw new InsufficientFundsException();
      balance -= amount;
    }

    double getBalance() {
      return balance;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    BankAccount account = new BankAccount(sc.nextDouble());
    double amount = sc.nextDouble();
    try {
      account.withdraw(amount);
      System.out.printf(Locale.US, "%.2f%n", account.getBalance());
    } catch (InsufficientFundsException e) {
      System.out.println("Insufficient funds");
    }
  }
}
