package Java_Workout.using_method;

import java.util.Scanner;

public class Maximum_of_2numbers_using_parameters_and_scan {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int a= scan.nextInt();
        int b = scan.nextInt();
        main(a,b);

    }
    static void main(int a, int b){
        if(a>b){
            System.out.println(a+ " is the greatest");
        }else{
            System.out.println(b+ " is greatest");
        }
    }
}
