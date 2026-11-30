import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q6_Day7 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    Map<String, Double> m = new TreeMap<>();
    for (int i = 0; i < n; i++) {
      String k = sc.next();
      m.put(k, m.getOrDefault(k, 0.0) + sc.nextDouble());
    }
    m.forEach((k, v) -> System.out.printf(Locale.US, "%s %.2f%n", k, v));
  }
}
