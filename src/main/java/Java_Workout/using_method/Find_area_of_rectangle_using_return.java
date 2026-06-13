package Java_Workout.using_method;

import java.util.Scanner;

public class Find_area_of_rectangle_using_return {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int length = scan.nextInt();
        int width = scan.nextInt();
        System.out.println(method( length, width));
    }
    static int method(int l,int w){
        int Area = l*w;
       return Area;

    }
}
