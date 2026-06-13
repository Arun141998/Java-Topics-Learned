package Collections.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class IntigerValue_IN_A_ArrayList {
    public static void main(String[]args){
        ArrayList<Integer> number = new ArrayList<Integer>();
        number.add(1);
        number.add(50);
        number.add(30);
        number.add(5);
        number.add(0);
        number.addFirst(10);
        number.removeFirst();
       System.out.println(number.contains(30));

        System.out.println(number);
        //using collection class inside it

        Collections.sort(number);
        System.out.println(number);

        //using for each loop
               for(Integer i :number ){
            System.out.println(i);
        }
    }
}
