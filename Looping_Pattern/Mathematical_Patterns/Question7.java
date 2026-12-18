package Looping_Pattern.Mathematical_Patterns;

import java.util.Scanner;

// 7. Find the sum of all factors of a number

public class Question7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any NUMBER");
        int num = sc.nextInt();

        int sum=0;

        for (int i = 1; i <= num; i++) {
            if (num%i==0) {
                sum += i;
            }
        }
        System.out.println("Sum of factor is "+ sum);

        sc.close();
    }

}
