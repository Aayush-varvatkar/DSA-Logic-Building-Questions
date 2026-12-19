package Looping_Pattern.Mathematical_Patterns;

import java.util.Scanner;

// Print first n terms of an arithmetic progression (a, d). 

public class Question9 {

    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter initial value");
        int initial = sc.nextInt();

        System.out.println("Enter common difference");
        int diff = sc.nextInt();

        System.out.println("Enter number of terms");
        int terms = sc.nextInt();

        int series = initial;
        System.out.println(initial);

        for (int i = 1; i < terms; i++) {
            series += diff;
            System.out.println(series);
        }




        sc.close();
        
    }
    
}
