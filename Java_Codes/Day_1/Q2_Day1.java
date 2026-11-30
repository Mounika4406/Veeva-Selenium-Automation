import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q2_Day1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int l = sc.nextInt(), r = sc.nextInt();
    List<Integer> primes = new ArrayList<>();
    for (int n = l; n <= r; n++) {
      if (n >= 2) {
        boolean ok = true;
        for (int d = 2; d * d <= n; d++)
          if (n % d == 0) {
            ok = false;
            break;
          }
        if (ok) primes.add(n);
      }
    }
    System.out.println(
        primes.isEmpty()
            ? "None"
            : primes.stream().map(String::valueOf).reduce((a, b) -> a + " " + b).orElse(""));
  }
}
