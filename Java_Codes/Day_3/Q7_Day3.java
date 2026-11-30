import java.util.*;

public class Q7_Day3 {
  private abstract static class Member {
    abstract int getLoanLimit();
  }

  private static class StudentMember extends Member {
    @Override
    int getLoanLimit() {
      return 3;
    }
  }

  private static class FacultyMember extends Member {
    @Override
    int getLoanLimit() {
      return 10;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String type = sc.next();
    int requestedBooks = sc.nextInt();
    Member member = type.equals("S") ? new StudentMember() : new FacultyMember();
    System.out.println(requestedBooks <= member.getLoanLimit() ? "Allowed" : "Denied");
  }
}
