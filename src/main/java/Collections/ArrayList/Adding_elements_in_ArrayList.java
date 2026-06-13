package Collections.ArrayList;

import java.util.ArrayList;

public class Adding_elements_in_ArrayList {
    public static void main(String[]args){
        ArrayList<String> car = new ArrayList<String>();
        car.add("BMW");   // adding elements inside an array
        car.add("Audi");// adding elements inside an array
        car.add("Benz");// adding elements inside an array
        car.add("Volvo");// adding elements inside an array
        System.out.println(car);
        car.add(0,"Ferari"); // Adding the elemet in 1st position (Note :  it wont remove the 1st element instead it will add the element in 1st positon)
        System.out.println(car);
    }
}
