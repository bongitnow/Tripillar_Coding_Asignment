//program with a method hat calcuates the factorial of a number using recursion
import java.util.Scanner;
public class m2p1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to calculate its factorial:");
        int num = sc.nextInt();
        long result = factorial(num);
        System.out.println("Factorial of " + num + " is: " + result);
        sc.close();
    }
    public static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            return n * factorial(n - 1);
        }
    }
}