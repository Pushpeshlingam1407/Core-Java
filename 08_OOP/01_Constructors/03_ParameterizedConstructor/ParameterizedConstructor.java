//todo: PARAMETERIZED CONSTRUCTOR - MATTER / NOTES

//* -- The process of creating a constructor with formal arguments by the programmer is called a Parameterized Constructor.

//* -- It helps the programmer initialize non-static properties during object creation itself.
//*     To call this constructor, the programmer must pass values that match the formal arguments.

//* -- The names of the formal arguments in a parameterized constructor do not need to be the same as the property names.
//*     However, using the same names is a convention followed in the IT industry.

//? The 'this' keyword is used to differentiate instance variables from local variables when they have the same name.

//todo: PARAMETERIZED CONSTRUCTOR - EXAMPLE

class Blueprint {

  int i;
  boolean b;

  Blueprint(int i, boolean b) {
    this.i = i;
    this.b = b;
  }
}

public class ParameterizedConstructor {

  public static void main(String[] args) {
    //? Creating an object using the Parameterized Constructor
    Blueprint obj = new Blueprint(10, true);

    //? CTE: No matching No-Argument Constructor
    // Blueprint obj2 = new Blueprint();

    System.out.println(obj.i);
    System.out.println(obj.b);
  }
}
