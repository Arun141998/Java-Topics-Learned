package Functions_OR_Methods;

import java.util.Scanner;

public class method_with_if_statement_using_Scanner {
static void method(int a){
    if(a < 18){
        System.out.println("Access denied " + a);
    }else {
        System.out.println("access granted ");
    }
}
public static void main(String[] args){
    Scanner scan = new Scanner(System.in);
    int age = scan.nextInt();
    //int checkage = age;
    method(age);

}
}
