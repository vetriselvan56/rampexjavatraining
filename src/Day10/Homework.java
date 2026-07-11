package Day10;

    class Drink {
    private String name;
    private double price;
    private int stock;

    // Constructor to initialize drink details
    public Drink(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Display details (for testing)
    public void displayDetails() {
        System.out.println("Drink Name: " + name);
        System.out.println("Price: ₹" + price);
        System.out.println("Stock: " + stock);
    }

    public static void main(String[] args) {
        // Create object using constructor
        Drink d1 = new Drink("Cola", 40.0, 10);

        // Show initialized details
        d1.displayDetails();
    }
}


