package OOPs;

public class Access_And_Modify_Attributes_in_AClass {
    int x;
    public static void main(String[]args){
        Access_And_Modify_Attributes_in_AClass obj1 = new Access_And_Modify_Attributes_in_AClass(); //object1
        obj1.x = 10; //Modifying the value of x to 10
        System.out.println(obj1.x);
        Access_And_Modify_Attributes_in_AClass obj2 = new Access_And_Modify_Attributes_in_AClass(); //Object2
        obj2.x=102; //Changing the value of x to 102 in object 2
        System.out.println(obj2.x);
    }
}
