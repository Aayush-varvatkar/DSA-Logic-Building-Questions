  package Looping_Pattern.Numeric_Looping;


// 7. Print all prime numbers between 1 and 100

public class Question7 {

    public static void main(String[] args) {

        boolean isprime = false;

        for (int i = 2; i <= 100; i++) {
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    isprime = false;
                    break;
                } else {
                    isprime = true;
                }
            }
            if (isprime == true) {
                System.out.println( i);
            }
        }
    }
}
