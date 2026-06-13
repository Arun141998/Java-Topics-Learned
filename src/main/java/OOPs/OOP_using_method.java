package OOPs;

public class OOP_using_method {  // Creating a Main class
    public void method1() {         //Creating a first method
        System.out.println("Method1");
    }

    public void method2(int num) {   //Creating a second method
        System.out.println("method2 is having a value of : "+num);
    }

    public static void main(String[] args) {
        OOP_using_method obj1 = new OOP_using_method();   //Creating an object
        obj1.method1(); // calling the first method using obj
        obj1.method2(10);   // calling the first method using obj and giving some values
    }
}