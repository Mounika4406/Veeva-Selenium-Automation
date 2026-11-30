import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q10_Day1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    long[] a = new long[n], pref = new long[n + 1];
    long total = 0;
    for (int i = 0; i < n; i++) {
      a[i] = sc.nextLong();
      total += a[i];
      pref[i + 1] = pref[i] + a[i];
    }
    int ans = -1;
    for (int i = 0; i < n; i++)
      if (pref[i] == total - pref[i + 1]) {
        ans = i;
        break;
      }
    System.out.println(ans);
  }
}
