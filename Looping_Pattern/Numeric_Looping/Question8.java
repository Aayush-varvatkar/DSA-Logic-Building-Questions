package Looping_Pattern.Numeric_Looping;

import java.util.Scanner;



// 8. Check if a number is prime or not


public class Question8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number");
        int number = sc.nextInt();

        boolean isprime = true;

        for (int j = 2; j < number; j++) {
            if (number % j == 0) {
                isprime = false;
                break;
            }
        }
        if (isprime == true) {
            System.out.println(number + " is prime");
        }
        else{
            System.out.println(number + " not prime");
        }

        sc.close();

    }

}
