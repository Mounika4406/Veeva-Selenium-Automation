import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q4_Day6 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    long a = sc.nextLong();
    int b = sc.nextInt();
    long result = 1;
    for (int i = 0; i < b; i++) result *= a;
    System.out.println(result);
  }
}
