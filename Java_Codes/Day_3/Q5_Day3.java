import java.util.*;

public class Q5_Day3 {
  private interface Payment {
    double pay(double amount);
  }

  private static class CardPayment implements Payment {
    @Override
    public double pay(double amount) {
      return amount * 1.02;
    }
  }

  private static class UpiPayment implements Payment {
    @Override
    public double pay(double amount) {
      return amount;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String type = sc.next();
    double amount = sc.nextDouble();
    Payment payment = type.equals("C") ? new CardPayment() : new UpiPayment();
    System.out.printf(Locale.US, "%.2f%n", payment.pay(amount));
  }
}
