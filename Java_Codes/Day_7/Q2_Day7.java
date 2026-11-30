import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q2_Day7 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    Integer[] a = new Integer[n];
    for (int i = 0; i < n; i++) a[i] = sc.nextInt();
    List<Integer> x = Arrays.stream(a).distinct().sorted().toList();
    System.out.println(x.isEmpty() ? "None" : x.toString().replaceAll("[\\[\\],]", ""));
  }
}
