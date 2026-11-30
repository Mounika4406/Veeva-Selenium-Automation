import java.util.*;

public class Q6_Day3 {
  private interface Printable {
    void printDocument(String document);
  }

  private interface Scannable {
    void scanDocument(String document);
  }

  private static class MultiFunctionPrinter implements Printable, Scannable {
    @Override
    public void printDocument(String document) {
      System.out.println("Printing " + document);
    }

    @Override
    public void scanDocument(String document) {
      System.out.println("Scanning " + document);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String printName = sc.next(), scanName = sc.next();
    MultiFunctionPrinter printer = new MultiFunctionPrinter();
    Printable printable = printer;
    Scannable scannable = printer;
    printable.printDocument(printName);
    scannable.scanDocument(scanName);
  }
}
