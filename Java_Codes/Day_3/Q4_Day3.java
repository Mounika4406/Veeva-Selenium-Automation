import java.util.*;

public class Q4_Day3 {
  private static class Employee {
    private final String name;
    protected final double salary;

    Employee(String name, double salary) {
      this.name = name;
      this.salary = salary;
    }

    String getName() {
      return name;
    }

    double calculateBonus() {
      return 0;
    }
  }

  private static class Manager extends Employee {
    Manager(String name, double salary) {
      super(name, salary);
    }

    @Override
    double calculateBonus() {
      return salary * 0.20;
    }
  }

  private static class Developer extends Employee {
    Developer(String name, double salary) {
      super(name, salary);
    }

    @Override
    double calculateBonus() {
      return salary * 0.15;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String type = sc.next();
    String name = sc.next();
    double salary = sc.nextDouble();
    Employee employee = type.equals("M") ? new Manager(name, salary) : new Developer(name, salary);
    System.out.println(employee.getName());
    System.out.printf(Locale.US, "%.2f%n", employee.calculateBonus());
  }
}
