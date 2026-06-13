package Java_study;

public class Login_page {
    public static void main(String[]args){
        String username = "Username";
        String password = "Password";
        if(username =="Username") {
            System.out.println("login username is valid ");
        }else
            System.out.println("login username is invalid ");

         if(password=="Password"){
            System.out.println("login password is valid ");
        } else
             System.out.println("login password is invalid ");

     if ((username =="Username")&&(password=="Password")) {
            System.out.println("Login successful");

        }else
        System.out.println("Login failed");
    }
}
