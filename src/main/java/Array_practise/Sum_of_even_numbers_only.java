package Array_practise;

public class Sum_of_even_numbers_only {
    public static void main(String[]args){
        int number[] = {1,2,3,4,5,6,7,8};
        int sum =0;
        for( int num :number){
            if(num %2==0){
                sum= sum +num;
            }

        }
        System.out.println(sum);
    }
}
