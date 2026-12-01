public class Bike {

  String brand;
  double capacityOfTank;
  double capacityOfBattery;
  double mileage;

  Bike(String brand, double mileage) {
    this.brand = brand;
    this.mileage = mileage;
  }

  Bike(String brand, double capacityOfTank, double mileage) {
    this(brand, mileage);
    this.capacityOfTank = capacityOfTank;
  }

  Bike(
    String brand,
    double capacityOfBattery,
    double mileage,
    boolean electric
  ) {
    this(brand, mileage);
    this.capacityOfBattery = capacityOfBattery;
  }

  void print() {
    System.out.println("Brand: " + brand);
    if (capacityOfTank > 0) {
      System.out.println("Petrol Tank capacity: " + capacityOfTank + " Litres");
    } else System.out.println(
      "Battery Capacity: " + capacityOfBattery + " Kwh"
    );
    System.out.println("Mileage: " + mileage + " km");
    System.out.println("------------------------------------");
  }
}
