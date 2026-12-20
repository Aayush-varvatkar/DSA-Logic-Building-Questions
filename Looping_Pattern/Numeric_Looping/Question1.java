package Looping_Pattern.Numeric_Looping;

import java.util.Scanner;

// 1. Count the number of digits in a given number

public class Question1 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number");
        int num = sc.nextInt();

        int temp = num;
        int count =0;

        while (temp>0) {
            temp /= 10;
            count ++;
        }
        System.out.println(num);
        System.out.println(count);

        sc.close();
    }
    
}
