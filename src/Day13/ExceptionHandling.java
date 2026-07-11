package Day13;

import java.net.Socket;
import java.util.Scanner;
public class ExceptionHandling {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");

        int a = 0;

        try {
            //int a = sc.nextInt();
            //System.out.println(a*a);
            a = sc.nextInt();
        }
        catch (Exception e){

        }
        System.out.println(a*a);
        System.out.println("Program Ended");
    }
}
