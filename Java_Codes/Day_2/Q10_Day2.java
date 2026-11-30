import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q10_Day2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    int left = 0, best = 0;
    Set<Character> seen = new HashSet<>();
    for (int right = 0; right < s.length(); right++) {
      while (seen.contains(s.charAt(right))) {
        seen.remove(s.charAt(left++));
      }
      seen.add(s.charAt(right));
      best = Math.max(best, right - left + 1);
    }
    System.out.println(best);
  }
}
