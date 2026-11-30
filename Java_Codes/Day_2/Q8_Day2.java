import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q8_Day2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine().replaceAll("\\s", "").toLowerCase(Locale.ROOT),
        b = sc.nextLine().replaceAll("\\s", "").toLowerCase(Locale.ROOT);
    char[] ca = a.toCharArray(), cb = b.toCharArray();
    Arrays.sort(ca);
    Arrays.sort(cb);
    System.out.println(Arrays.equals(ca, cb) ? "Yes" : "No");
  }
}
