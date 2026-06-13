package Array_practise;

import java.util.Arrays;

public class Assending_order {
    public static void main( String[]args){
        int[] a = {4,5,3,6,7,8};
        String[] str = {"ahar","change","bill","tackle"};

        //System.out.println(Arrays.toString(a));
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));

        Arrays.sort(str);
        System.out.println(Arrays.toString(str));
    }
}
