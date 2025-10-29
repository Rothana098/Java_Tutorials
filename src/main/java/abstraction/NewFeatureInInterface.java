package abstraction;
interface Customer {
    void purchase(int amount);
    default void displayDetails() {
        System.out.println("Customer are from India");
    }
    static void message() {
        System.out.println("Pay at time, get Quality goods");
    }
    private void processDetails() {
        System.out.println("It's private method processDetails()");
    }
    private static void formatMessage() {
        System.out.println("It's private method formatMessage()");
    }
}
class Retail implements Customer {

    @Override
    public void purchase(int amount) {
        System.out.println("Purchase goods worth Rs " + amount);
    }
    static void message() {
        System.out.println("Retail");
    }
}
class Wholesale implements Customer {

    @Override
    public void purchase(int amount) {
        System.out.println("Purchase goods worth Rs " + amount);
    }

    @Override
    public void displayDetails() {
        System.out.println("I am customer from USA");
    }
}
// Java 8 & 9
public class NewFeatureInInterface {
    public static void main(String[] args) {
        Customer customer1 = new Retail();
        customer1.purchase(25000);
        customer1.displayDetails();
        Customer customer2 = new Wholesale();
        customer2.purchase(50000);
        customer2.displayDetails();
        Customer.message();
        Retail.message();
    }
}