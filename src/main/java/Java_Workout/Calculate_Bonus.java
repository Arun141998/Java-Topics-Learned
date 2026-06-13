package Java_Workout;

public class Calculate_Bonus {
    public static void main(String[]args){
        int salary =27000; //need to understand how to use scanners.
        if (salary >= 50000){
            System.out.println("Right now the current salary is "+ salary + " So you will be given with 10% hike ie "+ ((salary/10)+salary));
        } else if (salary < 50000) {
            System.out.println("Right now the current salary is "+ salary + " So you will be given with 5% hike ie "+ ((salary/5)+salary));
        }
    }
}
