import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q6_Day8 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String p = sc.nextLine();
    int q = sc.nextInt();
    Map<String, String[]> m = new LinkedHashMap<>();
    try {
      if (new File(p).exists())
        for (String line : Files.readAllLines(Paths.get(p))) {
          String[] x = line.split(",", -1);
          m.put(x[0], new String[] {x[1], x[2]});
        }
      for (int i = 0; i < q; i++) {
        String op = sc.next();
        if (op.equals("SEARCH")) {
          String id = sc.next();
          String[] x = m.get(id);
          System.out.println(x == null ? "Not Found" : id + "," + x[0] + "," + x[1]);
        } else if (op.equals("UPDATE")) {
          String id = sc.next();
          String qty = sc.next();
          if (!m.containsKey(id)) System.out.println("Not Found");
          else {
            m.get(id)[1] = qty;
            System.out.println("Updated");
          }
        } else if (op.equals("DELETE")) {
          String id = sc.next();
          if (m.remove(id) == null) System.out.println("Not Found");
          else System.out.println("Deleted");
        } else {
          String id = sc.next(), name = sc.next(), qty = sc.next();
          if (m.containsKey(id)) System.out.println("Duplicate ID");
          else {
            m.put(id, new String[] {name, qty});
            System.out.println("Added");
          }
        }
      }
      try (BufferedWriter bw = new BufferedWriter(new FileWriter(p, false))) {
        for (var e : m.entrySet()) {
          String[] x = e.getValue();
          bw.write(e.getKey() + "," + x[0] + "," + x[1]);
          bw.newLine();
        }
      }
    } catch (IOException e) {
      System.out.println("File Error");
    }
  }
}
