import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q9_Day2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine(), w = sc.next();
    System.out.println(s.replace(w, w.toUpperCase(Locale.ROOT)));
  }
}
