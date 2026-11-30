import java.util.*;

public class Q6_Day4 {
  private static class UsernameTooShortException extends Exception {}

  private static class PasswordTooShortException extends Exception {}

  private static class WeakPasswordException extends Exception {}

  private static void validateCredentials(String username, String password)
      throws UsernameTooShortException, PasswordTooShortException, WeakPasswordException {
    if (username.length() < 5) throw new UsernameTooShortException();
    if (password.length() < 8) throw new PasswordTooShortException();
    if (!password.matches(".*\\d.*")) throw new WeakPasswordException();
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String username = sc.next(), password = sc.next();
    try {
      validateCredentials(username, password);
      System.out.println("Valid Credentials");
    } catch (UsernameTooShortException e) {
      System.out.println("Username too short");
    } catch (PasswordTooShortException e) {
      System.out.println("Password too short");
    } catch (WeakPasswordException e) {
      System.out.println("Weak password");
    }
  }
}
