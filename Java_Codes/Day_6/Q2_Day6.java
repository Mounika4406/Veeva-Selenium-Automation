import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q2_Day6 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    List<Integer> a = new ArrayList<>();
    for (int i = 0; i < n; i++) a.add(sc.nextInt());
    a.removeIf(x -> x % 2 == 0);
    System.out.println(a.isEmpty() ? "None" : a.toString().replaceAll("[\\[\\],]", ""));
  }
}
