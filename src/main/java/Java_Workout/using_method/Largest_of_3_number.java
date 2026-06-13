package Java_Workout.using_method;

import java.util.Scanner;

public class Largest_of_3_number {
    static int main(int a,int b, int c ) {
        if ((a > b) && (a > c)) {
            System.out.println("A is greater " + a);
           return a;
        } else if ((b > a) && (b > c)) {
            System.out.println("B is gretaer " + b);
            return b;
        } else  {
            System.out.println("c is greatest " + c);
           return c;
        }
    }
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int a= scan.nextInt();
        int b= scan.nextInt();
        int c = scan.nextInt();
        System.out.println(main(a,b,c));
    }
}
