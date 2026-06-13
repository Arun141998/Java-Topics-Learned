package Functions_OR_Methods;

public class If_staement_by_method_without_scan {
    static void mainmethod(int age){
        if(age <18){
            System.out.println("Access denied ");
        }else {
            System.out.println("access granted");
        }
    }
    public static void main(String[] args){
        mainmethod(20);
    }
}
