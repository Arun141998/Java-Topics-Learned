package Java_Workout.using_method;

import java.util.Scanner;

public class Find_odd_or_even_using_methods {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        method(num);
    }
    static void method(int num){
        if(num% 2==0){
            System.out.println("The given number"+ num+" +is a even number ");
        }else{
            System.out.println("The number "+num +" is an odd number");
        }
    }
}
