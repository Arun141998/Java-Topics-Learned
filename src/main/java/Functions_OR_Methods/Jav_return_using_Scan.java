package Functions_OR_Methods;

import java.util.Scanner;

public class Jav_return_using_Scan {
    static int method (int a){
        return a*2;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int a= scan.nextInt();
        System.out.println(method(a));
    }
}
