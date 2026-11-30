import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q8_Day6 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    double[] prices = new double[n];
    for (int i = 0; i < n; i++) prices[i] = sc.nextDouble();
    double discount = sc.nextDouble();
    for (int i = 0; i < n; i++)
      System.out.printf(
          Locale.US, "%.2f%s", prices[i] * (100 - discount) / 100, i < n - 1 ? " " : "");
    System.out.println();
  }
}
