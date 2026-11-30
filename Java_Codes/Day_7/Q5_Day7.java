import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q5_Day7 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int sum = 0;
    for (int i = 0; i < n; i++) {
      int x = sc.nextInt();
      if ((x & 1) != 0) sum += x * x;
    }
    System.out.println(sum);
  }
}
