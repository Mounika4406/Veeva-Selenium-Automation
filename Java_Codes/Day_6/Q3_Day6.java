import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q3_Day6 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    List<String> a = new ArrayList<>();
    for (int i = 0; i < n; i++) a.add(sc.next());
    a.sort((x, y) -> x.length() != y.length() ? x.length() - y.length() : x.compareTo(y));
    System.out.println(String.join(" ", a));
  }
}
