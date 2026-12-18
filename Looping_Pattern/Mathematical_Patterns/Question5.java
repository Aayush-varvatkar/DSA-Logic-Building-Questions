package Looping_Pattern.Mathematical_Patterns;

import java.util.Scanner;

// 5. Find LCM of two numbers using loop

public class Question5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number");
        int a = sc.nextInt();

        System.out.println("Enter second number");
        int b = sc.nextInt();


        // Approach 1

        int LCM =0;
        int nvalue = (a>b)? a:b;

        for( int i=nvalue; i<=(a*b); i++){
            if(i%a==0 && i%b==0){
                LCM = i;
                System.out.println(LCM);
                break;
            }
        }




        // Approach 2
        
/*    
        int LCM = 0;
        boolean found = false;

        for (int i = 1; i <= (a*b); i++) {
            for (int j = 1; j <= (a*b); j++) {
                if (a * i == b * j) {
                    LCM = a * i;
                    found = true;
                    System.out.println(LCM);
                    break;
                }
            }
            if (found == true) {
                break;
            }
        }

*/ 





        sc.close();
    }
}
