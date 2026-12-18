package Looping_Pattern.Mathematical_Patterns;

import java.util.Scanner;

// 8. Check if a number is a strong number (sum of factorials of digits = number).

public class Question8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int num = sc.nextInt();

        int digit;
        int sum=0,fact=1;
        int temp = num;

        while (temp>0) {
            digit = temp%10;

            for (int i = digit; i >0; i--) {
                fact*=i;
            }
            sum += fact;
            fact=1;
            
            temp/=10;
        }

        if (sum == num) {
            System.out.println("Strong Number");
        }
        else System.out.println("not an strong number");



        sc.close();
    }
}
