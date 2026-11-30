import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q7_Day5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    Map<String, Integer> m = new TreeMap<>();
    for (int i = 0; i < n; i++) {
      String p = sc.next();
      m.put(p, sc.nextInt());
    }
    int q = sc.nextInt();
    for (int i = 0; i < q; i++) {
      String p = sc.next();
      int c = sc.nextInt();
      if (m.containsKey(p)) {
        if (m.get(p) + c >= 0) m.put(p, m.get(p) + c);
      } else if (c > 0) m.put(p, c);
    }
    m.forEach((k, v) -> System.out.println(k + " " + v));
  }
}
