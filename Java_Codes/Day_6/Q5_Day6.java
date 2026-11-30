import java.util.*;

public class Q5_Day6 {
  private static class Employee {
    private final String name;
    private final double salary;

    Employee(String name, double salary) {
      this.name = name;
      this.salary = salary;
    }

    double getSalary() {
      return salary;
    }

    String getName() {
      return name;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    List<Employee> employees = new ArrayList<>();
    for (int i = 0; i < n; i++) employees.add(new Employee(sc.next(), sc.nextDouble()));
    double threshold = sc.nextDouble();
    employees.removeIf(employee -> employee.getSalary() < threshold);
    if (employees.isEmpty()) System.out.println("None");
    else {
      StringJoiner names = new StringJoiner(" ");
      employees.forEach(employee -> names.add(employee.getName()));
      System.out.println(names);
    }
  }
}
