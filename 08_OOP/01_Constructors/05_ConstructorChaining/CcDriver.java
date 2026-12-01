public class CcDriver {

  public static void main(String[] args) {
    ConstructorChaining c1 = new ConstructorChaining("Sai Abhinay", 78);
    ConstructorChaining c2 = new ConstructorChaining("Abhineeth", 89, 76.8);
    ConstructorChaining c3 = new ConstructorChaining(
      "Pushpesh",
      100,
      86.8,
      80.6
    );
    c1.print();
    c2.print();
    c3.print();
  }
}
