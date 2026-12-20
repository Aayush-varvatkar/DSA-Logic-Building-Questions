package Looping_Pattern.Numeric_Looping;

import java.util.Scanner;


// Sum of digit of numbers

public class Question4 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter any number");
        int num = sc.nextInt();

        int temp = num;
        // int lastdigit;
        int sum=0;

        while (temp>0) {

            // lastdigit = temp%10;
            // sum += lastdigit;
            // temp/=10;


            sum += (temp%10);
            temp/=10;
        }
        System.out.println(sum);

        sc.close();
    }
    
}
