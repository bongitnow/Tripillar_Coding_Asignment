//program  to demonstrate polymorphism using method overriding with a base class shape and derived classes circle and rectangle
// Base class
class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}

// Derived class Circle
class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a circle");
    }
}

// Derived class Rectangle
class Rectangle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a rectangle");
    }
}

public class m3p3 {
    public static void main(String[] args) {

        // Polymorphism
        Shape s= new Circle();
        s.draw();

        Shape s1 = new Rectangle();
        s1.draw();
    }
}