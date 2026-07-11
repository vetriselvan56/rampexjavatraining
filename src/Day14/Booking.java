package Day14;

import java.util.*;
public class Booking {

    public static void main(String[] args) {

        try {
            bookTicket();
        }
        catch(InvalidAgeException e) {
            //nothing mention in catch
            //e.printStackTrace();

            try {bookTicket();}
            catch(InvalidAgeException ee) {

            }
            finally {
                System.out.println("The Last Process is Done");
            }

        }
        System.out.println("Last Line");
    }
    public static void bookTicket() throws InvalidAgeException{

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Age:");
        int age = sc.nextInt();

        if (age < 18) {
            InvalidAgeException ex = new InvalidAgeException();
            throw ex;
        }
        else {
            System.out.println("Enter how many Tickets:");
            int ticketNos = sc.nextInt();
            System.out.println(ticketNos + " printed ");
        }

    }
}

class InvalidAgeException extends Exception {

    InvalidAgeException() {

        super("Dont Enter Invalid Age");
    }
}
