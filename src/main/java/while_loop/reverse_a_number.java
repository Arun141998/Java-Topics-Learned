package while_loop;

import java.util.Scanner;

public class reverse_a_number {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        int reverse = 0;
        while(number>0){
            reverse = reverse*10 +(number%10);
           number=number/10;
            System.out.println(reverse);
        }
    }
}
