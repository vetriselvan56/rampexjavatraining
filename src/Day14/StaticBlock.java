package Day14;

public class StaticBlock {

    static {
        System.out.println("Static Block Called");
    }

    public static void main(String[] args) {

        System.out.println("Main method called");
        bookTicket();
    }

    public static void bookTicket() {
        System.out.println("Ticket Booked");
    }
}