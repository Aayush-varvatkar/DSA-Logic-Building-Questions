package Looping_Pattern.Patterns;

import java.util.Scanner;

//  Print first n terms of a geometric progression (a, r).

public class Question1 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("*");
        }

        sc.close();
    }
}
