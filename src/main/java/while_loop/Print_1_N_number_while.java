package while_loop;

import java.util.Scanner;

public class Print_1_N_number_while {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        int i =1;
        while(i<= number){
            System.out.println(i);
            i++;

        }

    }
}
