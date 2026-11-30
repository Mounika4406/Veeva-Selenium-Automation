import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q5_Day5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    Map<Integer, Integer> m = new TreeMap<>();
    for (int i = 0; i < n; i++) m.put(sc.nextInt(), sc.nextInt());
    int k = sc.nextInt();
    System.out.println(m.containsKey(k) ? m.get(k) : "Not Found");
  }
}
