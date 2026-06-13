package Collections.ArrayList;

import java.util.ArrayList;

public class Acces_element_from_ArrayList_getMethod {
    public static void main(String[]args){
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("BMW");
        cars.add("Audi");// adding elements inside an array
        cars.add("Benz");// adding elements inside an array
        cars.add("Volvo");
        System.out.println(cars);
        String getfirstelement = cars.get(0);  //Storing the value in a differnt variable.
        System.out.println(getfirstelement);   // calling the avraibale to print it.

    }
}
