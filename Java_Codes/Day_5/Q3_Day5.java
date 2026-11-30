import java.io.*;
import java.math.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Q3_Day5 {
  private static class Employee {
    private final String id;
    private final String name;
    private final double salary;

    Employee(String id, String name, double salary) {
      this.id = id;
      this.name = name;
      this.salary = salary;
    }

    String getName() {
      return name;
    }

    double getSalary() {
      return salary;
    }

    void display() {
      System.out.printf(Locale.US, "%s %s %.2f%n", id, name, salary);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    List<Employee> employees = new ArrayList<>();
    for (int i = 0; i < n; i++)
      employees.add(new Employee(sc.next(), sc.next(), sc.nextDouble()));
    employees.sort(
        (a, b) -> {
          int c = Double.compare(a.getSalary(), b.getSalary());
          return c != 0 ? c : a.getName().compareTo(b.getName());
        });
    for (Employee employee : employees) employee.display();
  }
}
