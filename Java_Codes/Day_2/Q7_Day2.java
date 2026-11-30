import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q7_Day2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double x = sc.nextDouble();
    double ans = x >= 5000 ? x * .9 : x >= 2000 ? x * .95 : x;
    System.out.printf(Locale.US, "%.2f%n", ans);
  }
}
