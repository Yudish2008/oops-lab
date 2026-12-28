/*
 * Experiment 1: Sum of numbers from 1 to N
 * Student    : YUDISH R
 * Reg. No.   : 2117250020529
 * Department : CSE
 * College    : Rajalakshmi Institute of Technology
 *
 * Adapted from expt1/sum.java in https://github.com/yokeshwaranarunachalam/oop-lab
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
        System.out.println("Department: CSE");
        System.out.println("College: Rajalakshmi Institute of Technology");
        System.out.println("----------------------------");
        sc.close();
    }
}
