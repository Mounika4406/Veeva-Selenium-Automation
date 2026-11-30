import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q7_Day6 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = sc.next();
    boolean valid = s.matches(".*[A-Z].*") && s.matches(".*\\d.*");
    System.out.println(valid ? "Valid" : "Invalid");
  }
}
