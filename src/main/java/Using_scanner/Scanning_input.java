package Using_scanner;

import java.util.Scanner;

public class Scanning_input {
    public static void main(String[]args){
        Scanner name = new Scanner(System.in);  //scanner class
        System.out.println("username :");
        String username = name.nextLine();     // Reading an input for String value
        System.out.println(username);
    }
}
