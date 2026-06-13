package Array_practise.Workout;

public class To_find_an_element_is_present_or_not {
    public static void main(String[]args){
        String fruits[] = { "cherry","banana","coconut", "Apple"};
        for(int i=0; i<fruits.length;i++){
            if(fruits[i]=="Apple"){
                System.out.println("Is present");
                break;
            }else{
                System.out.println("Not present");
            }
        }
    }
}
