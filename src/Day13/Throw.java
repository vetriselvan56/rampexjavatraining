package Day13;

import java.util.*;
public class Throw {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        int a = 0;

        try{
            a = sc.nextInt();
        }

        catch(InputMismatchException e) {
            e.printStackTrace();
        }
        System.out.println("Got the Input");

        try {
            if (a > 10) {

                throw new ArithmeticException();

            }
        }

        catch(ArithmeticException e) {
            e.printStackTrace();
        }

        System.out.println(a);
        System.out.println("Program Ended Sucessfully");
    }
}