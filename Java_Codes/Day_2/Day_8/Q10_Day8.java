import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q10_Day8 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String p = sc.nextLine();
    String replacement = sc.nextLine();
    File f = new File(p);
    if (!f.exists()) {
      System.out.println("File Not Found");
      return;
    }
    try {
      String fileName = f.getName();
      int extensionIndex = fileName.lastIndexOf('.');
      String backupName =
          (extensionIndex > 0 ? fileName.substring(0, extensionIndex) : fileName) + ".bak";
      Path backup = f.toPath().resolveSibling(backupName);
      Files.copy(f.toPath(), backup, StandardCopyOption.REPLACE_EXISTING);
      Files.write(f.toPath(), replacement.getBytes());
      System.out.println("Updated with Backup");
    } catch (IOException e) {
      System.out.println("File Not Found");
    }
  }
}
