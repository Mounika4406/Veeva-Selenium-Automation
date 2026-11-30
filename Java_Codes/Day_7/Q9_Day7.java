import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q9_Day7 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    Map<String, Double> m = new HashMap<>();
    for (int i = 0; i < n; i++) {
      String name = sc.next();
      m.put(name, sc.nextDouble() * sc.nextDouble());
    }
    m.entrySet().stream()
        .sorted(
            (a, b) ->
                b.getValue().compareTo(a.getValue()) != 0
                    ? b.getValue().compareTo(a.getValue())
                    : a.getKey().compareTo(b.getKey()))
        .limit(Math.min(3, n))
        .forEach(e -> System.out.printf(Locale.US, "%s %.2f%n", e.getKey(), e.getValue()));
  }
}
