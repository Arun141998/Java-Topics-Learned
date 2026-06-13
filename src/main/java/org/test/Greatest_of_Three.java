package org.test;

public class Greatest_of_Three {
    public static void main(String[]args){
        int a=144;
        int b=21;
        int c=3;
        if ((a>b)&&(a>c)){
            System.out.println(a+" is greater");
        } else if ((b>a)&&(b>c)) {
            System.out.println(b+ " is greater");
        }else{
            System.out.println(c+ " is greater");
        }
    }
}
