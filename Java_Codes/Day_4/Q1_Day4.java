import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q1_Day4 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    try {
      int a = sc.nextInt(), b = sc.nextInt();
      if (b == 0) System.out.println("Division by zero");
      else System.out.println(a / b);
    } catch (Exception e) {
      System.out.println("Invalid Input");
    }
  }
}
