import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q10_Day7 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    List<Double> x = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      double v = sc.nextDouble();
      if (v >= 0 && v <= 100) x.add(v);
    }
    if (x.isEmpty()) System.out.println("No Valid Data");
    else System.out.printf(Locale.US, "%.2f%n", x.stream().mapToDouble(v -> v).average().orElse(0));
  }
}
