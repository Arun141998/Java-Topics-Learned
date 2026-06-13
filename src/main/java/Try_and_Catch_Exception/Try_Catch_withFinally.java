package Try_and_Catch_Exception;

public class Try_Catch_withFinally {
    public static void main(String args[]){
        try{
            String[] str = {"abc","bcd","xyz"};
            System.out.println(str[6]);
        }
        catch (Exception ev){
            System.out.println("No value found for that index");
        }finally {
            System.out.println("Exit from the code");
        }
    }
}
