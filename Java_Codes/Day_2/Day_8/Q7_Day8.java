import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q7_Day8 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String a = sc.nextLine(), b = sc.nextLine(), d = sc.nextLine();
    if (!new File(a).exists() || !new File(b).exists()) {
      System.out.println("Source File Not Found");
      return;
    }
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(d));
        BufferedReader br1 = new BufferedReader(new FileReader(a));
        BufferedReader br2 = new BufferedReader(new FileReader(b))) {
      String s;
      boolean first = true;
      for (BufferedReader br : new BufferedReader[] {br1, br2}) {
        while ((s = br.readLine()) != null) {
          if (!first) bw.newLine();
          bw.write(s);
          first = false;
        }
        br.close();
      }
      System.out.println("Merge Completed");
    } catch (IOException e) {
      System.out.println("Source File Not Found");
    }
  }
}
