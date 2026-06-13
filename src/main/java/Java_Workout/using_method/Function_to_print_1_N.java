package Java_Workout.using_method;

import java.util.Scanner;

public class Function_to_print_1_N {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
            int a = scan.nextInt();
            method(a);
    }
    static void method(int a){
        for(int i=1;i<=a;i++){
            System.out.println(i);
        }
    }
}
