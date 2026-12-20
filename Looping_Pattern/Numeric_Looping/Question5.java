package Looping_Pattern.Numeric_Looping;
import java.util.Scanner;


// 5. Check if a number is an Armstrong number.


public class Question5 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number");
        int num = sc.nextInt();

        int temp = num;
        int sum = 0, digit;

        int count = 0;
        while (temp>0) {
            temp = temp/10;
            count++;
        }

        temp = num;

        while (temp>0) {

            digit = temp%10;
            sum += Math.pow( digit,count );
            temp /= 10;
        }

        if (num==sum) {
            System.out.println("Armstrong Number");
        }
        else{
            System.out.println("Not");
        }

        sc.close();
    }
    
}
