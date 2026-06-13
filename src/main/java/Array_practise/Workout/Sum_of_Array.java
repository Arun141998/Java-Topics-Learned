package Array_practise.Workout;

public class Sum_of_Array {
    public static void main(String[]args) {
        int a[] = {10, 20, 30, 40, 50};
        int Sum = 0;
       /* for(int i=0;i<a.length;i++){  //Using Fo loop
            Sum = Sum +a[i];
        }
        System.out.println(Sum);
    }*/
        for (int num : a) {  // using For each loop
            Sum = Sum + num;
        }
        System.out.println(Sum);
    }
}
