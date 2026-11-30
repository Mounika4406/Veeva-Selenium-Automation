import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q2_Day2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    Map<Character, Integer> f = new LinkedHashMap<>();
    for (char c : s.toCharArray()) if (c != ' ') f.put(c, f.getOrDefault(c, 0) + 1);
    Character ans = null;
    for (var e : f.entrySet())
      if (e.getValue() == 1) {
        ans = e.getKey();
        break;
      }
    System.out.println(ans == null ? "None" : ans);
  }
}
