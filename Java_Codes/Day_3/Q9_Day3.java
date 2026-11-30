import java.util.*;

public class Q9_Day3 {
  private interface DiscountStrategy {
    double apply(double amount);
  }

  private static class RegularDiscount implements DiscountStrategy {
    @Override
    public double apply(double amount) {
      return amount * 0.95;
    }
  }

  private static class PremiumDiscount implements DiscountStrategy {
    @Override
    public double apply(double amount) {
      return amount * 0.85;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String type = sc.next();
    double amount = sc.nextDouble();
    if (amount < 0) {
      System.out.println("Invalid Amount");
      return;
    }
    DiscountStrategy strategy = type.equals("P") ? new PremiumDiscount() : new RegularDiscount();
    System.out.printf(Locale.US, "%.2f%n", strategy.apply(amount));
  }
}
