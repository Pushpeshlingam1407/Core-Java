public class CoDriver {

  public static void main(String[] args) {
    ConstructorOverloading c1 = new ConstructorOverloading(
      "Sai Abhinay",
      6288256789L,
      "saiabhinay@gamil.com",
      17,
      'M',
      87
    );
    ConstructorOverloading c2 = new ConstructorOverloading(
      "Abhineeth",
      9888256789L,
      "abhineeth@gamil.com",
      19,
      'M',
      90,
      87.6
    );
    ConstructorOverloading c3 = new ConstructorOverloading(
      "Pushpesh",
      6234256789L,
      "pushpesh@gamil.com",
      18,
      'M',
      100,
      86.8,
      80.6
    );

    c1.print();
    c2.print();
    c3.print();
  }
}
