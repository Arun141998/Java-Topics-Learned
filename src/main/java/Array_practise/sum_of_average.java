package Array_practise;

public class sum_of_average {
    public static void main(String[]args){
        int number[]={1,2,3,4,5,6};
        float sum =0;
        float avg= 0;
        for(int num :number){
            sum =sum+num;
        }
        System.out.println(sum);
        avg =sum/number.length;
        System.out.println(avg);
    }
}
