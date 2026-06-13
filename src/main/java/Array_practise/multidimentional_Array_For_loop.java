package Array_practise;

public class multidimentional_Array_For_loop {
    public static void main(String[]args){
        int number[][] ={{4,3,2,5},{3,2,1,9}};
        for(int i =0;i<number.length;i++){
           // System.out.println(i);
            for(int j =0;j<number[i].length;j++){
                System.out.println(number[i][j]);
            }
        }

    }
}
