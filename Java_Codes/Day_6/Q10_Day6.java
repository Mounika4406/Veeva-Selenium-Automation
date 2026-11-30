import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q10_Day6 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine().trim().replaceAll("\\s+", " ").toUpperCase().replace(' ', '-');
    System.out.println(s);
  }
}
