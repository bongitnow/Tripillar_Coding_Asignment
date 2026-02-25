//take student marks as input and prints corresponding grade using switch statement
import java.util.Scanner;
public class prg3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student marks:");
        int marks = sc.nextInt();
        char grade;
        switch (marks / 10) {
            case 10:
            case 9:
                grade = 'A';
                break;
            case 8:
                grade = 'B';
                break;
            case 7:
                grade = 'C';
                break;
            case 6:
                grade = 'D';
                break;
            default:
                grade = 'F';
        }
        System.out.println("The grade is: " + grade);
        sc.close();
    }
}

