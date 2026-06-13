package Using_Switch;

import java.util.Scanner;

public class Vouvel_or_constant {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        char ch = scan.next().toLowerCase().charAt(0);
        switch (ch) {
            case 'a':
                    System.out.println("the given char is a vouvel");
                    break;

            case 'e':
                System.out.println("the given char is a vouvel");
                break;
            case 'i':
                System.out.println("the given char is a vouvel");
                break;
            case 'o':
                System.out.println("the given char is a vouvel");
                break;
            case 'u':
                System.out.println("the given char is a vouvel");
                break;

            default:
                System.out.println("the given char"+" is constant");

        }
    }
}

