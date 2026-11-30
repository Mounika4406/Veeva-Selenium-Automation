import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q9_Day1 {
  private static class Calculator {
    int calculate(int a, int b) {
      return a + b;
    }

    int calculate(int a, int b, int c) {
      return a + b + c;
    }

    double calculate(double a, double b) {
      return a + b;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int op = sc.nextInt();
    Calculator calculator = new Calculator();
    if (op == 1) {
      int a = sc.nextInt(), b = sc.nextInt();
      System.out.println(calculator.calculate(a, b));
    } else if (op == 2) {
      int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
      System.out.println(calculator.calculate(a, b, c));
    } else {
      double a = sc.nextDouble(), b = sc.nextDouble();
      System.out.println(calculator.calculate(a, b));
    }
  }
}
