import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q7_Day7 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    Set<Integer> s = new TreeSet<>();
    for (int i = 0; i < n; i++) s.add(sc.nextInt());
    Integer[] a = s.toArray(Integer[]::new);
    System.out.println(a.length < 2 ? "None" : a[a.length - 2]);
  }
}
