package Array_practise;

public class Sum_of_array_using_forEach {
    public static void main(String[]args){
        int number[] = {10,20,30,40,50};
        int sum =0;
        int numbers = number.length;
        for(int num : number){
            sum = sum +num ;

        }
        System.out.println(sum);
    }
}
