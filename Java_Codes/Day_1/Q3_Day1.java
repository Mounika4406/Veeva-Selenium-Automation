import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q3_Day1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int u = sc.nextInt();
    double bill = 50;
    bill += Math.min(u, 100) * 1.5;
    if (u > 100) bill += Math.min(u - 100, 100) * 2.5;
    if (u > 200) bill += (u - 200) * 4;
    System.out.printf(Locale.US, "%.2f%n", bill);
  }
}
