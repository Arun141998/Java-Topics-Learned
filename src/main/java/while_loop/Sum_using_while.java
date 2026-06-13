package while_loop;

import java.util.Scanner;

public class Sum_using_while {
    public static void main(String[]args){
       // Scanner scan = new Scanner(System.in);
        int a = 10;
        int sum =0;
        while(a>0){
sum = sum+a;
         a=a-1;

        }
        System.out.println(sum);
    }
}
