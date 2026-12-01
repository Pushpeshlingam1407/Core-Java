//TODO: CONSTRUCTOR CHAINING - MATTER / NOTES

//* -- The process of calling one constructor inside another constructor
//*    by using a this() or super() statement is called constructor chaining.

//TODO: this():

//* -- It is a constructor calling statement which is used to call one constructor
//*    inside another constructor of the same class; that means it performs
//*    constructor chaining within the same class.

//TODO: Rules to use this() call statement:

//? 1. We can use the this() statement only in a constructor.
//? 2. The this() statement must be the first statement in the constructor.
//? 3. We can't use multiple this() statements in the same constructor,
//?    but we can use them in the same class.

//TODO: Note:

//* -- In Java, constructor recursion is not allowed. If we try to perform it,
//*    we will get a Compile-Time Error.
//* -- If a class consists of 'N' number of constructors, then we can use
//*    a maximum of 'N-1' number of this() statements.
//* -- The main purpose of the this() statement is to avoid repetition
//*    of code present in constructors.

public class ConstructorChaining {

  String name;
  double ten;
  double inter;
  double degree;

  void print() {
    System.out.println("Name: " + name);
    System.out.println("Tenth: " + ten);
    if (inter > 0) {
      System.out.println("Inter: " + inter);
    }
    if (degree > 0) {
      System.out.println("Degree: " + degree);
    }
    System.out.println("------------------------------");
  }

  ConstructorChaining(String name, double ten) {
    this.name = name;
    this.ten = ten;
  }

  ConstructorChaining(String name, double ten, double inter) {
    this(name, ten);
    this.inter = inter;
  }

  ConstructorChaining(String name, double ten, double inter, double degree) {
    this(name, ten, inter);
    this.degree = degree;
  }
}
