package Array_practise;

import java.util.Arrays;

public class ckeck_two_Arrys_are_equal {
    public static void main(String[]args){
        int[] a= {1,2,3};
        int b[] ={1,4,3};

        boolean check = Arrays.equals(a,b);
        if (check){
            System.out.println("equal");
        }else{
            System.out.println("Not equal");
        }
    }
}
