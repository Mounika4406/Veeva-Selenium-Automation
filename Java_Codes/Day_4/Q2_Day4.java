import java.util.*;

public class Q2_Day4 {
  private static class InvalidAgeException extends Exception {}

  private static void validateAge(int age) throws InvalidAgeException {
    if (age < 18 || age > 100) throw new InvalidAgeException();
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    try {
      validateAge(sc.nextInt());
      System.out.println("Eligible");
    } catch (InvalidAgeException e) {
      System.out.println("Invalid age");
    }
  }
}
