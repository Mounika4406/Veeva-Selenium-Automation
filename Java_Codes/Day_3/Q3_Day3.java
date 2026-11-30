import java.util.*;

public class Q3_Day3 {
  private static class Vehicle {
    private final String brand;
    private final int speed;

    Vehicle(String brand, int speed) {
      this.brand = brand;
      this.speed = speed;
    }

    String getBrand() {
      return brand;
    }

    int getSpeed() {
      return speed;
    }
  }

  private static class Car extends Vehicle {
    private final String fuelType;

    Car(String brand, int speed, String fuelType) {
      super(brand, speed);
      this.fuelType = fuelType;
    }

    void displayDetails() {
      System.out.println("Brand: " + getBrand());
      System.out.println("Speed: " + getSpeed());
      System.out.println("Fuel: " + fuelType);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    new Car(sc.next(), sc.nextInt(), sc.next()).displayDetails();
  }
}
