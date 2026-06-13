package Java_study;

public class Ticket_price {
    public static void main(String[]args){
        int age = 30;
        if(age < 12){
            System.out.println("childs age is below 12 with the ticket price of 5$");
        } else if ((age >=12)&&(age<= 60)) {
            System.out.println("Adults age is between 12 to 60 with the ticket price of 10$");
        } else if (age > 60) {
            System.out.println("For seniors the price is 7$");
        }

    }
}
