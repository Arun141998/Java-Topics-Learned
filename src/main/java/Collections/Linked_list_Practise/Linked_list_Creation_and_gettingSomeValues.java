package Collections.Linked_list_Practise;

import java.util.Collections;
import java.util.LinkedList;

public class Linked_list_Creation_and_gettingSomeValues {
    public static void main(String[]args){
        LinkedList<Integer> number = new LinkedList<Integer>();
        number.add(10);
        number.add(20);
        number.add(5);
        number.add(2);
        number.add(88);
        //Sorting the value
        Collections.sort(number);
        System.out.println(number);
       //to revrese a number
        Collections.sort(number.reversed());
        System.out.println(number);
    }
}
