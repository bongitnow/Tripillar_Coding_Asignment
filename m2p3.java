//program to demonstrate method overloading by creating multiple methods with the same name but different parameters
import java.util.Scanner;
public class m2p3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers to add:");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println("Sum of " + num1 + " and " + num2 + " is: " + add(num1, num2));
        
        System.out.println("Enter three numbers to add:");
        int num3 = sc.nextInt();
        System.out.println("Sum of " + num1 + ", " + num2 + ", and " + num3 + " is: " + add(num1, num2, num3));
        
        sc.close();
    }
    
    public static int add(int a, int b) {
        return a + b;
    }
    
    public static int add(int a, int b, int c) {
        return a + b + c;
    }
}