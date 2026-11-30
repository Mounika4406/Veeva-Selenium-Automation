import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q3_Day8 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String src = sc.next(), dest = sc.next();
    File sf = new File(src);
    if (!sf.exists()) {
      System.out.println("Source File Not Found");
      return;
    }
    try (BufferedReader br = new BufferedReader(new FileReader(sf));
        BufferedWriter bw = new BufferedWriter(new FileWriter(dest))) {
      String s;
      boolean first = true;
      while ((s = br.readLine()) != null) {
        if (!first) bw.newLine();
        bw.write(s);
        first = false;
      }
      System.out.println("Copy Completed");
    } catch (IOException e) {
      System.out.println("Source File Not Found");
    }
  }
}
