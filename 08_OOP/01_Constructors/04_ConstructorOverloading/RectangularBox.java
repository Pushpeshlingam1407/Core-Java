//TODO: CONSTRUCTOR OVERLOADING - EXAMPLE

public class RectangularBox {

  double length, breadth, height;

  RectangularBox(double length, double breadth) {
    this.length = length;
    this.breadth = breadth;
  }

  RectangularBox(double length, double breadth, double height) {
    this.length = length;
    this.breadth = breadth;
    this.height = height;
  }

  void area() {
    if (height > 0) System.out.println(
      "Area of 3d Rectangle: " + length * breadth * height
    );
    else System.out.println("Area of 2d Rectangle: " + length * breadth);
  }
}
