import java.util.*;

public class Q2_Day3 {
  private abstract static class Shape {
    abstract double area();
  }

  private static class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
      this.radius = radius;
    }

    @Override
    double area() {
      return 3.14 * radius * radius;
    }
  }

  private static class Rectangle extends Shape {
    private final double length;
    private final double width;

    Rectangle(double length, double width) {
      this.length = length;
      this.width = width;
    }

    @Override
    double area() {
      return length * width;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String type = sc.next();
    Shape shape;
    if (type.equals("C")) shape = new Circle(sc.nextDouble());
    else shape = new Rectangle(sc.nextDouble(), sc.nextDouble());
    System.out.printf(Locale.US, "%.2f%n", shape.area());
  }
}
