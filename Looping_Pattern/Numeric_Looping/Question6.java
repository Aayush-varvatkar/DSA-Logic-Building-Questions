package Looping_Pattern.Numeric_Looping;
import java.util.Scanner;


// 6. Check if a number is a perfect number.

//  a positive integer that equals the sum of its proper divisors
//  28: Proper divisors are 1, 2, 4, 7, and 14 → 1 + 2 + 4 + 7 + 14 = 28

public class Question6 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number");
        int num = sc.nextInt();

        int sum = 0;

        for (int i = 1; i < num; i++) {
            if (num%i==0) {
                sum += i;
            }
        }
        if (sum == num) {
            System.out.println("Perfect Number");
        }
        else{
            System.out.println("Not");
        }

        sc.close();
    }
    
}
