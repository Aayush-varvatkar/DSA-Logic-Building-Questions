package Looping_Pattern.Mathematical_Patterns;

import java.util.Scanner;

// 3. Print all numbers between a and b divisible by 7

public class Question3 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter lower limit");
        int a = sc.nextInt();

        System.out.println("Enter highest limit");
        int b = sc.nextInt();

        for(int i=a; i<=b; i++){
            if (i%7 == 0) {
                System.out.println(i);
            }
        }
        sc.close();
    }
}
