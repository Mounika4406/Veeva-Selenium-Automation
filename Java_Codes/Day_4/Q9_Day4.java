import java.util.*;

public class Q9_Day4 {
  private static class InvalidAmountException extends Exception {}

  private static class InsufficientFundsException extends Exception {}

  private static double[] transfer(double source, double destination, double amount)
      throws InvalidAmountException, InsufficientFundsException {
    if (amount <= 0 || destination < 0) throw new InvalidAmountException();
    if (amount > source) throw new InsufficientFundsException();
    return new double[] {source - amount, destination + amount};
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double source = sc.nextDouble(), destination = sc.nextDouble(), amount = sc.nextDouble();
    try {
      double[] balances = transfer(source, destination, amount);
      System.out.printf(
          Locale.US, "Source: %.2f%nDestination: %.2f%n", balances[0], balances[1]);
    } catch (InvalidAmountException e) {
      System.out.println("Invalid Amount");
    } catch (InsufficientFundsException e) {
      System.out.println("Insufficient funds");
    }
  }
}
