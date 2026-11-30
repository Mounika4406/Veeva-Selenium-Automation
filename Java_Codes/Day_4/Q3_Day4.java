import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q3_Day4 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] a = new int[n];
    for (int i = 0; i < n; i++) a[i] = sc.nextInt();
    int idx = sc.nextInt();
    try {
      System.out.println(a[idx]);
    } catch (ArrayIndexOutOfBoundsException e) {
      System.out.println("Index out of range");
    }
  }
}
