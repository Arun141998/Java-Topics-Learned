package while_loop;

public class Even_number_between_1_to_20 {
    public static void main(String[]args){
        int a= 0;
        int sum_Of_even = 0;
        while(a<=20){
            sum_Of_even = sum_Of_even+a;
            System.out.println(a);
            a = a+2;
           // a++;
        }
        System.out.println(sum_Of_even);
    }
}
