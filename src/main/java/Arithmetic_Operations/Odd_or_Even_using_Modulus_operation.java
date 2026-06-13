package Arithmetic_Operations;

public class Odd_or_Even_using_Modulus_operation {
    public static void main(String[] args) {
        int input = 233;
       int output =input % 2;
        System.out.println("remainder is " +output);
    if (output == 0){
        System.out.println("given Input id even " + input);

    }else {
        System.out.println("Given Input is odd "+ input);
    }
    }
}
