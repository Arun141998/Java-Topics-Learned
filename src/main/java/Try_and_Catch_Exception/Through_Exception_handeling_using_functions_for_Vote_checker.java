package Try_and_Catch_Exception;

public class Through_Exception_handeling_using_functions_for_Vote_checker {
    static void method(int age){
        try {
            if (age < 18) {
                throw new ArithmeticException("Not eligible to vote");
                //throw new Exception();
            } else {
                System.out.println("Access to vote");
            }
        }
        catch (Exception ex){
            System.out.println("Error in the code");
        }
    }
    public static void main(String args[]){
        method(10);
    }
}
