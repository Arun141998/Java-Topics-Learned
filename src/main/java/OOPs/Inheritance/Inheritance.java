package OOPs.Inheritance;

public class Inheritance {   // Parent class
    String brand = "ford";    //Creating a Parent Attribute

    public void horn() {  //Parents method
        System.out.println("Honk Honk");
    }
}
    class car extends Inheritance { // Child class extends Parent class
        String ModelName = "Mustang";  //creating a child Attribute
public static void main(String[] args){
    car obj = new car(); //Creating object for child class
     obj.horn();  // calling the parent method inside the child class
    System.out.println(obj.brand +" & "+ obj.ModelName); // Printing both the Parent and Child Attributes
}
    }

