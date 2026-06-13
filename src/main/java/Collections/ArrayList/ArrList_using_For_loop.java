package Collections.ArrayList;

import java.util.ArrayList;

public class ArrList_using_For_loop {
    public static void main(String[]args){
        ArrayList<String> name = new ArrayList<String>();
        name.add("Hari");
        name.add("rahul");
        name.add("ram");
        for(int i=0; i<name.size();i++){
            System.out.println(name.get(i));
        }
    }
}
