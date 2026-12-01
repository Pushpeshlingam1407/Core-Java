//// TODO: CONSTRUCTOR OVERLOADING - MATTER / NOTES

//* The process of creating multiple constructors with the same class name but
//*     different formal arguments is known as constructor overloading.

//! In a class, we can create any number of constructors, but their
//!     formal arguments should be different.

//? The main purpose of constructor overloading is to provide
//?     flexibility for the end user to create objects in different ways.

public class ConstructorOverloading {

  String name;
  long contact;
  String email;
  int age;
  char gender;
  double ten;
  double inter;
  double degree;

  //// TODO: PRINT METHOD

  void print() {
    System.out.println("Name: " + name);
    System.out.println("Contact: " + contact);
    System.out.println("Email: " + email);
    System.out.println("Age: " + age);
    System.out.println("Gender: " + gender);
    System.out.println("Tenth: " + ten);

    if (inter > 0) {
      System.out.println("Inter: " + inter);
    }

    if (degree > 0) {
      System.out.println("Degree: " + degree);
    }
    System.out.println("--------------------------------");
  }

  //// TODO: CONSTRUCTOR OVERLOADING

  //* Constructor 1 - Accepts 6 arguments

  ConstructorOverloading(
    String name,
    long contact,
    String email,
    int age,
    char gender,
    double ten
  ) {
    this.name = name;
    this.contact = contact;
    this.email = email;
    this.age = age;
    this.gender = gender;
    this.ten = ten;
  }

  //* Constructor 2 - Accepts 7 arguments

  ConstructorOverloading(
    String name,
    long contact,
    String email,
    int age,
    char gender,
    double ten,
    double inter
  ) {
    this.name = name;
    this.contact = contact;
    this.email = email;
    this.age = age;
    this.gender = gender;
    this.ten = ten;
    this.inter = inter;
  }

  //* Constructor 3 - Accepts 8 arguments

  ConstructorOverloading(
    String name,
    long contact,
    String email,
    int age,
    char gender,
    double ten,
    double inter,
    double degree
  ) {
    this.name = name;
    this.contact = contact;
    this.email = email;
    this.age = age;
    this.gender = gender;
    this.ten = ten;
    this.inter = inter;
    this.degree = degree;
  }
}
