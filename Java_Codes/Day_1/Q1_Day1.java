import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q1_Day1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    long n = Math.abs(sc.nextLong());
    long sum = 0;
    while (n > 0) {
      sum += n % 10;
      n /= 10;
    }
    System.out.println(sum);
  }
}
