import java.util.*;

public class Q8_Day4 {
  private static class InvalidFileNameException extends Exception {}

  private static void validateFileName(String fileName) throws InvalidFileNameException {
    if (fileName.trim().isEmpty() || fileName.contains("/") || fileName.contains("\\"))
      throw new InvalidFileNameException();
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    try {
      validateFileName(sc.nextLine());
      System.out.println("Valid File Name");
    } catch (InvalidFileNameException e) {
      System.out.println("Invalid File Name");
    }
  }
}
