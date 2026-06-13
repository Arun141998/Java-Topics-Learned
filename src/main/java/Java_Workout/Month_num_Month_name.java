package Java_Workout;

public class Month_num_Month_name {
    public static void main(String[]args) {
        int month_num = 5;
        String Monthname;
        if ((month_num>= 1)&&(month_num <=12)) {
            if (month_num == 1) {
                System.out.println("January");
            } else if (month_num == 2) {
                System.out.println("February");
            } else if (month_num == 3) {
                System.out.println("March");
            } else if (month_num == 4) {
                System.out.println("April");
            } else if (month_num == 5) {
                System.out.println("May");
            } else if (month_num == 6) {
                System.out.println("June");
            } else if (month_num == 7) {
                System.out.println("July");
            } else if (month_num == 8) {
                System.out.println("August");
            } else if (month_num == 9) {
                System.out.println("September");
            } else if (month_num == 10) {
                System.out.println("October");
            } else if (month_num == 11) {
                System.out.println("November");
            } else if (month_num == 12) {
                System.out.println("December");
            }
        }else {
            System.out.println("invalid month number");
        }
    }
}
