import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q5_Day4 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    try {
      String s = sc.next();
      try {
        System.out.println("Parsed value: " + Integer.parseInt(s));
      } catch (NumberFormatException e) {
        System.out.println("Invalid number");
      }
    } finally {
      System.out.println("Cleanup completed");
    }
  }
}
