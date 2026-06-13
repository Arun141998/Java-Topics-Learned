package Do_while_loop;

import java.util.Scanner;

public class Sum_using_do_While {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int sum = 0;
        do {
            System.out.println(a);
            sum = sum + a;
            a = a + 2;
        }
        while (a <= 20);
    }
}
