import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q8_Day5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] a = new int[n];
    for (int i = 0; i < n; i++) a[i] = sc.nextInt();
    int m = sc.nextInt();
    int[] b = new int[m];
    for (int i = 0; i < m; i++) b[i] = sc.nextInt();
    int i = 0, j = 0;
    StringJoiner s = new StringJoiner(" ");
    while (i < n && j < m) s.add("" + (a[i] <= b[j] ? a[i++] : b[j++]));
    while (i < n) s.add("" + a[i++]);
    while (j < m) s.add("" + b[j++]);
    System.out.println(s);
  }
}
