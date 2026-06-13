package Using_Switch;

import java.util.Scanner;

public class Simple_calculator {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        //getting an input a
        int a = scan.nextInt();
        int b= scan.nextInt();

        char ch =scan.next().charAt(1);
        switch(ch){
            case '+':
                System.out.println("addidtion"+(a+b));
            break;
            case '-':
                System.out.println(a-b);
                break;
            case '*':
                System.out.println(a*b);
                break;
            case'/':
                System.out.println(a/b);
                break;
            default:
                System.out.println("invalid value " );
        }
    }
}
