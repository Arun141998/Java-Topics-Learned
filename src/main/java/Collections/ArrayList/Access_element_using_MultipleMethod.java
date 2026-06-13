package Collections.ArrayList;

import java.util.ArrayList;

public class Access_element_using_MultipleMethod {
    public static void main(String[]args){
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("BMW");
        cars.add("Audi");
        cars.add("Benz");
        cars.add("Volvo");
        System.out.println("Array list "+cars);
        //To change /replace an element : use set method
        cars.set(1,"Honda");
        System.out.println("After replacing the 2nd element to Honda "+cars);
       // To remove or delete an element : use remove method
        cars.remove(0);
        System.out.println("After removing the 1st element BMW "+cars);
        //To find the size of an Array list : use size method.(Note: We cannot use the length type inside an arraylist)
       int size = cars.size();
       System.out.println("To find the count of Array list "+size);
    }
}
