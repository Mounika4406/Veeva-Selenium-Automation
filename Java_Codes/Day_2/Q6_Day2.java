import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q6_Day2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = sc.next();
    StringBuilder out = new StringBuilder();
    for (int i = 0; i < s.length(); ) {
      int j = i;
      while (j < s.length() && s.charAt(j) == s.charAt(i)) j++;
      int len = j - i;
      out.append(s.charAt(i));
      if (len > 1) out.append(len);
      i = j;
    }
    System.out.println(out.length() < s.length() ? out : s);
  }
}
