import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q3_Day7 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    double[] a = new double[n];
    for (int i = 0; i < n; i++) a[i] = sc.nextDouble();
    double m = sc.nextDouble();
    double[] x = Arrays.stream(a).map(v -> v * 1.1).filter(v -> v >= m).sorted().toArray();
    if (x.length == 0) System.out.println("None");
    else {
      StringJoiner s = new StringJoiner(" ");
      for (double v : x) s.add(String.format(Locale.US, "%.2f", v));
      System.out.println(s);
    }
  }
}
