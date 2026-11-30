import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q6_Day1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] a = new int[n];
    for (int i = 0; i < n; i++) a[i] = sc.nextInt();
    int k = sc.nextInt() % n;
    if (n > 0) {
      k = (k + n) % n;
      for (int i = n - k; i < n; i++) System.out.print(a[i] + " ");
      for (int i = 0; i < n - k; i++) System.out.print(a[i] + (i < n - k - 1 ? " " : ""));
      System.out.println();
    }
  }
}
