package Using_scanner;

import java.util.Scanner;

public class Check_grade_baseed_on_Marks {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        int mark = scan.nextInt();
        if ((mark >=90)&&(mark <=100)){
            System.out.println("Grade : A+");
        }
        else if((mark <90)&&(mark>=80)){
            System.out.println("Grade : A");
        } else if ((mark >=50)&&(mark <80)) {
            System.out.println("Grade : B");
        }else if((mark <50)&&(mark >=1)){
            System.out.println("Grade : C");
        }else
            System.out.println("invalid number");
    }

}
