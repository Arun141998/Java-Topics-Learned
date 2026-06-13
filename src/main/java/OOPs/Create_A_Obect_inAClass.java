package OOPs;

public class Create_A_Obect_inAClass {
    int x = 5;
    int j=10;
}

    class first {    //Class 1--Note : There is 1 drawback only the first class will be executed
        public static void main( String[] args){
            Create_A_Obect_inAClass MyObj = new Create_A_Obect_inAClass();
           System.out.println(MyObj.x);
        }
    }
    class two {    //class two
         public static void main( String args[]){
            Create_A_Obect_inAClass MyObj = new Create_A_Obect_inAClass();
            System.out.println(MyObj.j);
        }
     }

