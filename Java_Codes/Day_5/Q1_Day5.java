import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q1_Day5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    LinkedHashSet<String> s = new LinkedHashSet<>();
    for (int i = 0; i < n; i++) s.add(sc.next());
    System.out.println(String.join(" ", s));
  }
}
