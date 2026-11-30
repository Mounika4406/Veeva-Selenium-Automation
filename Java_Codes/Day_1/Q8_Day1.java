import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q8_Day1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    long best = Long.MIN_VALUE, cur = 0;
    for (int i = 0; i < n; i++) {
      long x = sc.nextLong();
      cur = Math.max(x, cur + x);
      best = Math.max(best, cur);
    }
    System.out.println(best);
  }
}
