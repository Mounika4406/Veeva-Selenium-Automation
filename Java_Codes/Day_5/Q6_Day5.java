import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q6_Day5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    Map<Integer, Integer> m = new HashMap<>();
    for (int i = 0; i < n; i++) {
      int x = sc.nextInt();
      m.put(x, m.getOrDefault(x, 0) + 1);
    }
    int k = sc.nextInt();
    List<Map.Entry<Integer, Integer>> l = new ArrayList<>(m.entrySet());
    l.sort(
        (a, b) ->
            b.getValue() != a.getValue() ? b.getValue() - a.getValue() : a.getKey() - b.getKey());
    StringJoiner sj = new StringJoiner(" ");
    for (int i = 0; i < Math.min(k, l.size()); i++) sj.add("" + l.get(i).getKey());
    System.out.println(sj);
  }
}
