package Array_practise;

public class Largest_from_an_array {
    public static void main( String[]args){
         int[] numbers = {1,2,3,4,5};
         int num = numbers[0];
         for(int i=1;i<numbers.length;i++){
             if(numbers[i] >num){
                num = numbers[i];

             }

         }
        System.out.println(num);
    }
}
