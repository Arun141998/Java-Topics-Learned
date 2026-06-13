package while_loop;

public class Sum_of_odd {
    public static void main(String[]args){
        int a=1;
        int sum = 0;
        while(a<=20){
            System.out.println(a);
            sum = sum +a;
            a=a+2;
            //a++;
        }
        System.out.println(sum);
    }
}
