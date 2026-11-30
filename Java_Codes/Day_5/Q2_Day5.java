import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q2_Day5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    sc.useDelimiter("\\A");
    String[] words = sc.next().toLowerCase(Locale.ROOT).split("\\s+");
    TreeMap<String, Integer> m = new TreeMap<>();
    for (String word : words) {
      String w = word.replaceAll("^\\p{Punct}+|\\p{Punct}+$", "");
      if (!w.isEmpty()) m.put(w, m.getOrDefault(w, 0) + 1);
    }
    m.forEach((k, v) -> System.out.println(k + "=" + v));
  }
}
