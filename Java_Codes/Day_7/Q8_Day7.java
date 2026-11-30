import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q8_Day7 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    sc.nextLine();
    for (int i = 0; i < n; i++) {
      String s = sc.nextLine().trim();
      StringJoiner j = new StringJoiner(".");
      for (String w : s.split("\\s+"))
        if (!w.isEmpty()) j.add(w.substring(0, 1).toUpperCase(Locale.ROOT));
      System.out.println(j + ".");
    }
  }
}
