package Array_practise;

public class Multi_Array_using_for_each {
    public static void main(String[]args){
        int number[][] = {{1,2,3},{4,5,6}};
        for(int[] num : number){
    for( int j : num){
    System.out.println(j);
    }
        }
    }
}
