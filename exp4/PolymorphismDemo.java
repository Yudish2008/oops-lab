// Exp 4: Runtime Polymorphism
class Shape { double area() { return 0; } String type() { return "Shape"; } }
class Circle extends Shape {
    double r; Circle(double r) { this.r = r; }
    double area() { return Math.PI * r * r; }
    String type() { return "Circle"; }
}
class Square extends Shape {
    double s; Square(double s) { this.s = s; }
    double area() { return s * s; }
    String type() { return "Square"; }
}

public class PolymorphismDemo {
    public static void main(String[] args) {
        System.out.println("Name: Yudish R | Reg No: 2117250020529");
        System.out.println("Exp 4: Polymorphism\n");
        Shape[] shapes = { new Circle(3), new Square(4), new Circle(1.5) };
        for (Shape sh : shapes)
            System.out.printf("%s area = %.2f%n", sh.type(), sh.area());
    }
}
