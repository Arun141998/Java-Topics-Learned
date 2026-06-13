package Array_practise;

public class Sum_Of_Array {
    public static void main(String[]args){
        int[] number ={10,20,30,40,50};
        int sum =0 ;
        int num =number[0];
        for(int i=0; i<number.length;i++) {
            sum = sum + number[i];
            // System.out.println(sum);
       /* for(int num : number){
        sum = sum +num;
        }*/
        }
       System.out.println(sum);

    }
}
