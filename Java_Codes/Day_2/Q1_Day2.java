import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q1_Day2 {
  private static class Student {
    private final int rollNumber;
    private final String name;
    private final double marks;

    Student(int rollNumber, String name, double marks) {
      this.rollNumber = rollNumber;
      this.name = name;
      this.marks = marks;
    }

    void displayDetails() {
      System.out.println("RollNo: " + rollNumber);
      System.out.println("Name: " + name);
      System.out.printf(Locale.US, "Marks: %.1f%n", marks);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int roll = sc.nextInt();
    String name = sc.next();
    double marks = sc.nextDouble();
    new Student(roll, name, marks).displayDetails();
  }
}
