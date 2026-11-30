import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q4_Day1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    long largest = Long.MIN_VALUE, second = Long.MIN_VALUE;
    for (int i = 0; i < n; i++) {
      long x = sc.nextLong();
      if (x > largest) {
        second = largest;
        largest = x;
      } else if (x > second && x != largest) second = x;
    }
    System.out.println(second == Long.MIN_VALUE ? "None" : second);
  }
}
