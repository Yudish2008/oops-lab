/*
 * Experiment 1: Sum of numbers from 1 to N
 * Student    : YUDISH R
 * Reg. No.   : 2117250020529
 */
import java.util.Scanner;

public class Student {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int n;
        System.out.println("Enter the limit:");
        n = sc.nextInt();
        if (n >= 0) {
            for (int i = 0; i <= n; i++) {
                sum += i;
            }
            System.out.println("Sum from 1 to " + n + " is:" + sum);
        } else {
            System.out.println("Invalid input:N cannot be negative");
        }

        System.out.println("----------------------------");
        System.out.println("Name: YUDISH R");
        System.out.println("Reg. no: 2117250020529");
        System.out.println("----------------------------");
        sc.close();
    }
}
