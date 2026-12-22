package Looping_Pattern.Numeric_Looping;

import java.util.Scanner;

// Print Fibonacci series up to n terms


public class Question9 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int nvalue = sc.nextInt();

        int first=0, second=1, result;

        System.out.println(first);
        System.out.println(second);
        for(int index=1; index <= nvalue-2; index++){
            result = first + second;
            first = second;
            second = result;
            System.out.println(result);
        }


        sc.close();
    }
    
}
