package Java_study;

public class Num_divisible_3_5_both {
    public static void main(String[]args) {
        int num = 3;
        if ((num % 3 == 0) || (num % 5 == 0)) {
            System.out.println(num + " is divisible by both 3 and 5");
            if (num % 3 == 0) {
                System.out.println(num + " is divisible by 3");
            } else if (num % 5 == 0) {
                System.out.println("is divisible by 5");
            }
        }
        else
                System.out.println("not divisible by 5 and 3");

        }
    }

