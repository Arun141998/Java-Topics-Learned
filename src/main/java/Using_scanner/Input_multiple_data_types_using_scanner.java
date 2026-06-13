package Using_scanner;

import java.util.Scanner;

public class Input_multiple_data_types_using_scanner {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Starts Test");
        String username = scan.nextLine();    //getting a string value
        System.out.println("User name is "+ username);
        int age = scan.nextInt();        //getting a intiger
        System.out.println("User age is "+ age);
        float mark =scan.nextFloat();     //getting an decimal value
        System.out.println("Mark is "+ mark);
    }
}
