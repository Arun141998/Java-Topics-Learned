package Java_Workout.using_method;

import java.util.Scanner;

public class Factorial_of_a_number {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        System.out.println(method(num));

    }

    static int method(int num) {
        int fact = 1;
        for (int i = 1; i <= num; i++) {
            fact = fact * i;

        }
       // System.out.println(fact);
        return fact ;
    }
}
