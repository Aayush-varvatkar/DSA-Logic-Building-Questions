package Looping_Pattern.Patterns;
import java.util.Scanner;


// 6. Print a Right-Aligned Triangle of Stars

public class Question4 {
        public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int i=1; i<=n; i++){
            for(int j=0; j<(n-i); j++){
                System.out.print(" ");
            }
            for(int k=1; k<=i; k++){
                System.out.print("*");
            }
            System.out.println();
        }


        sc.close();
    }
}
