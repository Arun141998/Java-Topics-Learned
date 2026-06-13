package org.test;

public class Vote_checker {
    public static void main(String[]args){
        int age = 80;
        if (age >=18){
            //System.out.println(age + " Eligible to vote");
            if (age >= 18) {
                System.out.println(age + " Eligible to vote "+"Who are you going to vote ?");
            }

        }else {
            System.out.println(age +" is not-Eligible to vote");
        }
    }
}
