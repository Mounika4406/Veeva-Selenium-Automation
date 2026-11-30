import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q9_Day8 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String in = sc.next(), out = sc.next();
    String word = sc.next();
    try (BufferedReader br = new BufferedReader(new FileReader(in));
        BufferedWriter bw = new BufferedWriter(new FileWriter(out))) {
      String s;
      while ((s = br.readLine()) != null)
        if (s.toLowerCase(Locale.ROOT).contains(word.toLowerCase(Locale.ROOT))) {
          bw.write(s);
          bw.newLine();
        }
      System.out.println("Filter Completed");
    } catch (IOException e) {
      System.out.println("File Error");
    }
  }
}
