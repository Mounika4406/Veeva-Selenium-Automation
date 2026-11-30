import java.util.*;

public class Q1_Day3 {
  private static class Employee {
    private final int employeeId;
    private final String name;
    private double salary;

    Employee(int employeeId, String name, double salary) {
      this.employeeId = employeeId;
      this.name = name;
      this.salary = salary;
    }

    int getEmployeeId() {
      return employeeId;
    }

    String getName() {
      return name;
    }

    double getSalary() {
      return salary;
    }

    boolean setSalary(double salary) {
      if (salary < 0) return false;
      this.salary = salary;
      return true;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Employee employee = new Employee(sc.nextInt(), sc.next(), sc.nextDouble());
    double newSalary = sc.nextDouble();
    if (!employee.setSalary(newSalary)) System.out.println("Invalid Salary");
    System.out.printf(Locale.US, "%.2f%n", employee.getSalary());
  }
}
