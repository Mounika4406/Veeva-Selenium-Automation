import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q7_Day1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int c = sc.nextInt();
    if (c == 1) {
      double r = sc.nextDouble();
      System.out.printf(Locale.US, "%.2f%n", 3.14 * r * r);
    } else if (c == 2) {
      double l = sc.nextDouble(), w = sc.nextDouble();
      System.out.printf(Locale.US, "%.2f%n", l * w);
    } else if (c == 3) {
      double b = sc.nextDouble(), h = sc.nextDouble();
      System.out.printf(Locale.US, "%.2f%n", 0.5 * b * h);
    } else System.out.println("Invalid Choice");
  }
}
