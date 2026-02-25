//prog that uses a default constructor and parameterized constructor and parameterized constructor to initialize objects of a class student
class Student {
    String name;
    int age;

    // Default constructor
    Student() {
        this.name = "Unknown";
        this.age = 0;
    }

    // Parameterized constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
public class m2p4 {
    public static void main(String[] args) {
        // Using default constructor
        Student student1 = new Student();
        System.out.println("Student 1:");
        student1.display();

        // Using parameterized constructor
        Student student2 = new Student("Alice", 20);
        System.out.println("\nStudent 2:");
        student2.display();
    }
}

