package Functions_OR_Methods;

public class Java_return_using_variable {
    static String name(String hi){
        String s = (hi + " there");
        return s;
    }
    public static void main(String[] args){
        String s= name("hellow");
        System.out.println(s);
    }
}
