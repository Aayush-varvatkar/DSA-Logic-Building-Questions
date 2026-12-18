package Looping_Pattern.Mathematical_Patterns;

import java.util.Scanner;

// 6. Print all factors of a given number

public class Question6 {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any NUMBER");
        int num = sc.nextInt();

        for (int i = 1; i <= num; i++) {
            if (num%i==0) {
                System.out.println(i);
            }
        }

        sc.close();
    }
}
