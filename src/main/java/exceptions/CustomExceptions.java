package exceptions;

import java.io.IOException;

public class CustomExceptions {
    public static void main(String[] args) {
        try {
            System.out.println(findCustomer("cust1"));
        } catch (CustomerNotFoundException | IOException e) {
            System.out.println("Exception caught is :: " + e);
        }
    }
    private static String findCustomer(String name) throws CustomerNotFoundException, IOException {
        String[] customers = Customer.getCustomers();
        for (String s : customers) {
            if (name.equals(s)) {
                System.out.println("Customer exists");
                return s;
            }
        }
        throw new CustomerNotFoundException("Customer not exists");
    }
}
class Customer {
    private static final String[] customers = {"cust1", "cust2", "cust3"};
    public static String[] getCustomers() {
        return customers;
    }
}
class CustomerNotFoundException extends RuntimeException {
    public CustomerNotFoundException(String message) {
        super(message);
    }
}