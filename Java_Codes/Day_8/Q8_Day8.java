import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q8_Day8 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String p = sc.next();
    int roll = sc.nextInt();
    String name = sc.next();
    double marks = sc.nextDouble();
    Map<String, Object> x = new HashMap<>();
    try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(p))) {
      out.writeObject(new StudentSerializable(roll, name, marks));
      try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(p))) {
        StudentSerializable s = (StudentSerializable) in.readObject();
        System.out.println(s.roll + " " + s.name + " " + String.format(Locale.US, "%.1f", s.marks));
      }
    } catch (IOException | ClassNotFoundException e) {
      System.out.println("Serialization Error");
    }
  }

  static class StudentSerializable implements Serializable {
    private static final long serialVersionUID = 1L;
    int roll;
    String name;
    double marks;

    StudentSerializable(int roll, String name, double marks) {
      this.roll = roll;
      this.name = name;
      this.marks = marks;
    }
  }
}
