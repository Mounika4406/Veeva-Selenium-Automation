import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q4_Day2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String a = sc.next(), b = sc.next();
    System.out.println(
        a.length() == b.length() && ("" + b + b).contains(a) && b.length() > 0 ? "Yes" : "No");
  }
}
