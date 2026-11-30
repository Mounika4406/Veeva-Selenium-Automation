import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q4_Day8 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String p = sc.nextLine();
    int n = sc.nextInt();
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(p, true))) {
      for (int i = 0; i < n; i++) {
        int roll = sc.nextInt();
        String name = sc.next();
        bw.write(roll + "," + name);
        bw.newLine();
      }
      System.out.println("Records Appended");
    } catch (IOException e) {
      System.out.println("File Error");
    }
  }
}
