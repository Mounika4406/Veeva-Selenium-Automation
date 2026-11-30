import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q9_Day5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    Map<String, List<String>> g = new TreeMap<>();
    for (int i = 0; i < n; i++) {
      String w = sc.next();
      char[] c = w.toLowerCase().toCharArray();
      Arrays.sort(c);
      g.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(w);
    }
    List<String> keys = new ArrayList<>(g.keySet());
    for (String k : keys) {
      List<String> v = g.get(k);
      v.sort(String::compareTo);
    }
    keys.sort((x, y) -> g.get(x).get(0).compareTo(g.get(y).get(0)));
    for (String k : keys) {
      List<String> v = g.get(k);
      System.out.println(String.join(" ", v));
    }
  }
}
