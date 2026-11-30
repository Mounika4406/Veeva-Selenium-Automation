import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q2_Day8 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String p = sc.nextLine();
    File f = new File(p);
    if (!f.exists()) {
      System.out.println("File Not Found");
      return;
    }
    int lines = 0, words = 0, chars = 0;
    try (BufferedReader br = new BufferedReader(new FileReader(f))) {
      String s;
      while ((s = br.readLine()) != null) {
        lines++;
        chars += s.length();
        words += s.trim().isEmpty() ? 0 : s.trim().split("\\s+").length;
      }
    } catch (IOException e) {
      System.out.println("File Not Found");
      return;
    }
    System.out.println("Lines: " + lines);
    System.out.println("Words: " + words);
    System.out.println("Characters: " + chars);
  }
}
