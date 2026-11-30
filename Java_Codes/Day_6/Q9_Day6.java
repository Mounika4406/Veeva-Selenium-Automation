import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q9_Day6 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    List<Integer> p = new ArrayList<>(), np = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      int x = sc.nextInt();
      boolean prime = x >= 2;
      for (int d = 2; d * d <= x && prime; d++) if (x % d == 0) prime = false;
      if (prime) p.add(x);
      else np.add(x);
    }
    Collections.sort(p);
    Collections.sort(np);
    System.out.println(p.isEmpty() ? "None" : p.toString().replaceAll("[\\[\\],]", ""));
    System.out.println(np.isEmpty() ? "None" : np.toString().replaceAll("[\\[\\],]", ""));
  }
}
