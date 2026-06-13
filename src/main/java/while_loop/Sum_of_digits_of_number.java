package while_loop;

import java.util.Scanner;

public class Sum_of_digits_of_number {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        int sum =0;

        while(number >0){
            sum = sum +number%10;
            number = number/10;
            System.out.println(sum);
        }
    }
}
