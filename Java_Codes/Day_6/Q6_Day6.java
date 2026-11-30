import java.util.*;

public class Q6_Day6 {
  private static class Student {
    private final String name;
    private final int marks;

    Student(String name, int marks) {
      this.name = name;
      this.marks = marks;
    }

    String getName() {
      return name;
    }

    int getMarks() {
      return marks;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    List<Student> students = new ArrayList<>();
    for (int i = 0; i < n; i++) students.add(new Student(sc.next(), sc.nextInt()));
    students.sort(
        (a, b) -> {
          int result = Integer.compare(b.getMarks(), a.getMarks());
          return result != 0 ? result : a.getName().compareTo(b.getName());
        });
    for (Student student : students)
      System.out.println(student.getName() + " " + student.getMarks());
  }
}
