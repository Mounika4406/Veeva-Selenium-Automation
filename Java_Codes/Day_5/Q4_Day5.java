import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q4_Day5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    Set<Integer> a = new TreeSet<>();
    for (int i = 0; i < n; i++) a.add(sc.nextInt());
    int m = sc.nextInt();
    Set<Integer> b = new HashSet<>();
    for (int i = 0; i < m; i++) b.add(sc.nextInt());
    a.retainAll(b);
    System.out.println(a.isEmpty() ? "None" : a.toString().replaceAll("[\\[\\],]", ""));
  }
}
