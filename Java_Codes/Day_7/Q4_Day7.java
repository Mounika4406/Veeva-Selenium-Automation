import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q4_Day7 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    sc.useDelimiter("\\A");
    String[] words = sc.next().trim().split("\\s+");
    String best =
        Arrays.stream(words)
            .map(w -> w.replaceAll("^\\W+|\\W+$", ""))
            .filter(w -> !w.isEmpty())
            .sorted(
                (a, b) ->
                    b.length() != a.length() ? b.length() - a.length() : a.compareToIgnoreCase(b))
            .findFirst()
            .orElse("");
    System.out.println(best);
  }
}
