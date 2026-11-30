import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q5_Day8 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String input = sc.useDelimiter("\\A").next();
    String[] lines = input.split("\\R", -1);
    String p;
    String word;
    if (lines.length > 1) {
      p = lines[0].trim();
      word = lines[1].trim();
    } else {
      String line = lines[0].trim();
      int split = line.lastIndexOf(' ');
      if (split < 0) {
        System.out.println("File Not Found");
        return;
      }
      p = line.substring(0, split).trim();
      word = line.substring(split + 1).trim();
    }
    File f = new File(p);
    if (!f.exists()) {
      System.out.println("File Not Found");
      return;
    }
    int count = 0;
    try (BufferedReader br = new BufferedReader(new FileReader(f))) {
      String s;
      while ((s = br.readLine()) != null) {
        Matcher m =
            Pattern.compile("\\b" + Pattern.quote(word) + "\\b", Pattern.CASE_INSENSITIVE)
                .matcher(s);
        while (m.find()) count++;
      }
    } catch (IOException e) {
      System.out.println("File Not Found");
      return;
    }
    System.out.println(count);
  }
}
