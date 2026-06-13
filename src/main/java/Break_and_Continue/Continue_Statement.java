package Break_and_Continue;

import java.util.Scanner;

public class Continue_Statement {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int input = scan.nextInt();
        for(input =1;input<9;input++){
            if(input==3){
                continue;
            }
            System.out.println(input);
        }
    }
}
