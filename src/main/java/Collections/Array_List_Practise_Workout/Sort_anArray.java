package Collections.Array_List_Practise_Workout;

import javax.swing.plaf.synth.SynthLookAndFeel;
import java.util.Collections;
import java.util.LinkedList;

public class Sort_anArray {
    public static void main(String[]args){
        LinkedList<Integer> list = new LinkedList<Integer>();
        list.add(10);
        list.add(12);
        list.add(19);
        list.add(30);
        list.add(554);

        Collections.sort(list);
        System.out.println(list);
    Collections.reverse(list);
        System.out.println(list);
    }
}
