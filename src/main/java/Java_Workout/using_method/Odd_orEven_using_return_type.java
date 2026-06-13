package Java_Workout.using_method;

import java.util.Scanner;

public class Odd_orEven_using_return_type {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        System.out.println(main(num));
    }
    static int main(int num){
        if (num %2 == 0){
            System.out.println("the number is even");
            return num;
        }else {
            System.out.println("the number is odd");
            return num;
        }
    }
}
