package Java_Workout.using_method;

import java.util.Scanner;

public class Print_square_value_using_parameters { //getting a
    public static void main( String[]args){
        Scanner scan = new Scanner(System.in);
        int a= scan.nextInt();
        Mymethod(a);
    }
    static void Mymethod(int b){
        System.out.println(b*b);
    }
}
