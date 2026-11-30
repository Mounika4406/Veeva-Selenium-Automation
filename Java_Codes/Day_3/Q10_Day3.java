import java.util.*;

public class Q10_Day3 {
  private static class Wallet {
    private double balance;

    Wallet(double balance) {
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
    Wallet wallet = new Wallet(sc.nextDouble());
    int q = sc.nextInt();
    for (int i = 0; i < q; i++) {
      String operation = sc.next();
      double amount = sc.nextDouble();
      if (amount <= 0) System.out.println("Invalid Amount");
      else if (operation.equals("D")) {
        wallet.deposit(amount);
        System.out.printf(Locale.US, "%.2f%n", wallet.getBalance());
      } else if (!wallet.withdraw(amount)) {
        System.out.println("Insufficient Balance");
      } else {
        System.out.printf(Locale.US, "%.2f%n", wallet.getBalance());
      }
    }
  }
}
