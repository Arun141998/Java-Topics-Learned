package Java_Workout.using_method;

import java.util.Scanner;

public class Return_the_square_of_number {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int a= scan.nextInt();
        System.out.println(method(a));
    }
    static int method(int b){
       int c= b*b;
       return c;
    }
}
