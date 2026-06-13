package Array_practise.Workout;

public class to_find_average_in_array {
    public static void main(String[]args){
        int a[] = {1,5,7,9,-2,-10,20};
        float avg,sum =0;
        for(int i=0; i<a.length;i++){
            sum = sum +a[i];
        }
        avg= sum/a.length;
        System.out.println(avg);
    }
}
