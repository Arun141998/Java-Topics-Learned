package OOPs;

public class Creating_Multiple_objects_in_Aclass {
    int num1 =0;
    int num2 =10;
}
class One {
    public static void main(String args[]) {
        Creating_Multiple_objects_in_Aclass Obj1 = new Creating_Multiple_objects_in_Aclass();
        Creating_Multiple_objects_in_Aclass obj2 = new Creating_Multiple_objects_in_Aclass();
        System.out.println(Obj1.num1);
        System.out.println(obj2.num2);
    }
}
