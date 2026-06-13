package Collections.HashMAP_creation;

import java.util.HashMap;

public class HashMAp_creation {
    public static void main(String[]args){
        HashMap<String, String> name = new HashMap<String, String>();
        name.put("name1","Ram");
        name.put("name2","Rahul");
        System.out.println(name);
        System.out.println(name.get("name1"));
    }
}
