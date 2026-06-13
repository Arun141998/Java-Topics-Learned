package Collections.Array_List_Practise_Workout;

import java.util.ArrayList;

public class Find_Maximum_number_In_Array {
    public static void main(String[]args){
        ArrayList<Integer> number =new ArrayList<Integer>();
        number.add(29);
        number.add(43);
        number.add(22);
        number.add(15);
        number.add(22);
        System.out.println(number);
        //changing a value in the 1st index
        number.set(1,57);
        int max =number.get(0) ;
        //by using for loop
       /* for(int i=1;i< number.size();i++){
            if(max < number.get(i)){
                max=number.get(i);
            }
        }*/

        //by using For each loop
        for(int i :number ){
            if(max < i){
                max = i;
            }
        }
        System.out.println(max);

    }
}
