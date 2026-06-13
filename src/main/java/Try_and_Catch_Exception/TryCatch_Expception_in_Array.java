package Try_and_Catch_Exception;

public class TryCatch_Expception_in_Array {
    public static void main(String args[]){
        try {
        int[] num ={1,2,3,4};
        System.out.println(num[8]); // It will through an error
        }
        catch (Exception except){
            System.out.println("This index number is OFS");
        }
    }
}
