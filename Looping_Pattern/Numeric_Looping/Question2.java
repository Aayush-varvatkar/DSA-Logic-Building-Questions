package Looping_Pattern.Numeric_Looping;

import java.util.Scanner;

// 2. Print the reverse of a given number.

public class Question2 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number");
        int num = sc.nextInt();

        int temp = num;
        int rev = 0;

        while (temp>0) {
            rev *= 10;
            rev += (temp % 10);
            temp /= 10;
        }

        System.out.println(num);
        System.out.println(rev);

        sc.close();         
    }
    
}
