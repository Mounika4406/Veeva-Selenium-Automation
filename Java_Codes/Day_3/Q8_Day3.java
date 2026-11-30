import java.util.*;

public class Q8_Day3 {
  private static class Notification {
    void send(String recipient) {
      System.out.println("Notification sent to " + recipient);
    }
  }

  private static class EmailNotification extends Notification {
    @Override
    void send(String recipient) {
      System.out.println("Email sent to " + recipient);
    }
  }

  private static class SMSNotification extends Notification {
    @Override
    void send(String recipient) {
      System.out.println("SMS sent to " + recipient);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String type = sc.next(), recipient = sc.next();
    Notification notification =
        type.equals("E") ? new EmailNotification() : new SMSNotification();
    notification.send(recipient);
  }
}
