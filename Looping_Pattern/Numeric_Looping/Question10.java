package Looping_Pattern.Numeric_Looping;

import java.util.Scanner;

// sum of n terms of fibonacci series..

public class Question10 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int nvalue = sc.nextInt();

        int first =0, second=1;
        int result;
        int sum = first + second;

        System.out.println(first);
        System.out.println(second);
        
        for (int index =1 ; index <= nvalue-2; index++) {
            result = first + second;
            first = second;
            second = result;
            sum += result;
            System.out.println(result);
        }
        System.out.println(sum + " is the sum");

        sc.close();
    }
    
}
