import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q10_Day5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    PriorityQueue<int[]> q =
        new PriorityQueue<>((a, b) -> a[1] != b[1] ? b[1] - a[1] : a[0] - b[0]);
    for (int i = 0; i < n; i++) q.add(new int[] {sc.nextInt(), sc.nextInt()});
    StringJoiner s = new StringJoiner(" ");
    while (!q.isEmpty()) s.add("" + q.poll()[0]);
    System.out.println(s);
  }
}
