package Collections.Array_List_Practise_Workout;

import java.util.ArrayList;

public class Search_an_element_in_Array {
    public static void main(String[]args){
        ArrayList<String> list = new ArrayList<String>();
        list.add("egg");
        list.add("milk");
        list.add("bread");
        list.add("meat");
            if(list.contains("bread")){
                System.out.println("contains the item"+ list);
            }else{
                System.out.println("not contains");
            }
        }
    }

