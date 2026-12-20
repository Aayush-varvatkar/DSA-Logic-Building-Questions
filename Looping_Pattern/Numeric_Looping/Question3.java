package Looping_Pattern.Numeric_Looping;

import java.util.Scanner;

// Print the palindrome number
// any number that stays the same when its digits are reversed

public class Question3 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number");
        int num = sc.nextInt();

        int temp = num;
        int rev = 0;

        while (temp>0) {
            rev*=10;
            rev += (temp%10);
            temp/=10;
        }

        System.out.println("reversed number is " + rev);

        if (num==rev) {
            System.out.println("Number is palindrome");
        }
        else{
            System.out.println("not an palimdrome");
        }

        sc.close();
    }
    
}
