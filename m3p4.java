//Program to demonstrate the difference between method overriding anPd method overloading
// Method Overloading
class MathOperation {

    // same method name, different parameters
    void add(int a, int b) {
        System.out.println("Sum (int): " + (a + b));
    }

    void add(double a, double b) {
        System.out.println("Sum (double): " + (a + b));
    }
}

// Method Overriding 
class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a circle");
    }
}

//Main Class 
public class m3p4 {
    public static void main(String[] args) {

        // Method Overloading
        MathOperation ob = new MathOperation();
        ob.add(5, 3);        // calls int version
        ob.add(2.5, 1.5);    // calls double version

        // Method Overriding
        Shape s = new Circle(); // parent reference, child object
        s.draw();               // overridden method called
    }
}




