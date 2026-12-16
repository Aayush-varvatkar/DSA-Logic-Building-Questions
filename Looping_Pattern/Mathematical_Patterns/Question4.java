package Looping_Pattern.Mathematical_Patterns;

import java.util.Scanner;

// 4. Find HCF (GCD) of two numbers using loops

public class Question4 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number");
        int a = sc.nextInt();

        System.out.println("Enter second number");
        int b = sc.nextInt();

        int nval, HCF=0;

        if (a>b) {
            nval =b;
        } else{ nval = a;}

        for(int i=1; i<=nval; i++){
            if (a%i==0 && b%i==0) {
                // System.out.println(i);
                 HCF = i;
            }
        }
        System.out.println(HCF);

        sc.close();
    }
}
