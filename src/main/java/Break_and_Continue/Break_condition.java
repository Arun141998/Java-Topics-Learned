package Break_and_Continue;

import java.util.Scanner;

public class Break_condition {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int input =scan.nextInt();
          for(input=0;input <=10;input++){
              if (input==4){
                  break;

              }
              System.out.println(input);
          }
    }
}
