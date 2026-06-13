package Java_Workout.using_method;

import java.util.Scanner;

public class Sum_of_digits_using_return {
    static int method(int a){
           int sum = 0;
           while(a>0){
               sum = sum+a %10;
              a =a/10;
           }
       return sum;
    }
    public static void main (String[]args){
        Scanner scan = new Scanner(System.in);
        int a= scan.nextInt();
        System.out.println(method(a));
    }
}
