import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q1_Day8 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String p = sc.nextLine();
    File f = new File(p);
    try {
      if (f.exists()) System.out.println("Already Exists");
      else System.out.println(f.createNewFile() ? "Created" : "Unable to Create");
    } catch (IOException e) {
      System.out.println("Unable to Create");
    }
  }
}
