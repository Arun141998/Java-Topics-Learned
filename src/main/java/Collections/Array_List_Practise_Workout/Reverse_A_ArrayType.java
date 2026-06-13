package Collections.Array_List_Practise_Workout;

import java.util.Collections;
import java.util.TreeSet;

public class Reverse_A_ArrayType {
    public static void main(String[]args){
        TreeSet<String> grocery = new TreeSet<String>();
        grocery.add("Gee");
        grocery.add("Milk");
        grocery.add("Dhal");
        grocery.add("Meat");
        System.out.println(grocery);
        Collections.reverseOrder();
        System.out.println(grocery);


    }
}
