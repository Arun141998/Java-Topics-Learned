package Collections.HashMAP_creation;

import java.util.HashMap;

public class HashMAp_using_For_each {
    public static void main(String[]args){
        HashMap<String, Integer> person = new HashMap<String,Integer>();
        person.put("Rahul",10);
        person.put("Ram",25);  // ram = key, 25 = value
        person.put("Hari",43);
       // person.clear();
       System.out.println(person.size());
        // to iterate only the key
        for(String i : person.keySet()){
            System.out.println(i);

        }
        //to iterate only the value
        for(int i : person.values()){
            System.out.println(i);
        }
    }
}
