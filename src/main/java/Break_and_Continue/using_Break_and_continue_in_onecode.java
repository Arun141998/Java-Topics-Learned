package Break_and_Continue;

public class using_Break_and_continue_in_onecode {
    public static void main(String[]args){
        for(int i=1; i<=10;i++){
            if(i==4){
                break;
            }
            if(i==9){
                continue;
            }
            System.out.println(i);
        }
    }
}
