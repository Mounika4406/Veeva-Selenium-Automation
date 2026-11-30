import java.util.*;

public class Q10_Day4 {
  private static class InvalidIndexException extends Exception {}

  private static int getElement(int[] values, int index) throws InvalidIndexException {
    if (index < 0 || index >= values.length) throw new InvalidIndexException();
    return values[index];
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    if (n == 0) {
      System.out.println("Empty array");
      return;
    }
    int[] values = new int[n];
    for (int i = 0; i < n; i++) values[i] = sc.nextInt();
    int index = sc.nextInt();
    try {
      System.out.println(getElement(values, index));
    } catch (InvalidIndexException e) {
      System.out.println("Invalid index");
    }
  }
}
