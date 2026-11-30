import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q5_Day2 {
  private static class Product {
    private final String productId;
    private final String name;
    private final double price;

    Product(String productId, String name, double price) {
      this.productId = productId;
      this.name = name;
      this.price = price;
    }

    void display() {
      System.out.printf(Locale.US, "%s %s %.2f%n", productId, name, price);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String id = sc.next(), name = sc.next();
    double price = sc.nextDouble();
    if (price < 0) System.out.println("Invalid Price");
    else new Product(id, name, price).display();
  }
}
