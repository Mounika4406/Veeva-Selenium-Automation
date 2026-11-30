import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q7_Day4 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String line = sc.nextLine();
    try {
      long sum = 0;
      for (String f : line.split(",", -1)) {
        if (f.isEmpty()) throw new NumberFormatException();
        sum += Long.parseLong(f.trim());
      }
      System.out.println(sum);
    } catch (NumberFormatException e) {
      System.out.println("Invalid Data");
    }
  }
}
