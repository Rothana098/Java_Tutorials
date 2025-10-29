package abstraction;

abstract class Vehicle {
    abstract void display();
    void wash() {
        System.out.println("Washing vehicles");
    }
}

class Car extends Vehicle {

    @Override
    void display() {
        System.out.println("This is a car");
    }
    void wash() {
        System.out.println("Washing my car");
    }
}

class Bike extends Vehicle {

    @Override
    void display() {
        System.out.println("This is a bike");
    }
}

public class AbstractClassConcept {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.display();
        v.wash();
    }
}
