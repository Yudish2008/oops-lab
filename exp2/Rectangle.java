// Exp 2: Constructors and Method Overloading
public class Rectangle {
    double length, width;

    Rectangle() { length = 1; width = 1; }
    Rectangle(double side) { length = width = side; }
    Rectangle(double l, double w) { length = l; width = w; }

    double area() { return length * width; }
    double area(double scale) { return length * width * scale; }

    public static void main(String[] args) {
        System.out.println("Name: Yudish R | Reg No: 2117250020529");
        System.out.println("Exp 2: Constructors and Overloading\n");
        Rectangle a = new Rectangle();
        Rectangle b = new Rectangle(4);
        Rectangle c = new Rectangle(5, 3);
        System.out.println("Default area: " + a.area());
        System.out.println("Square area: " + b.area());
        System.out.println("Rectangle area: " + c.area());
        System.out.println("Scaled (x2) area: " + c.area(2));
    }
}
