package Inheritance;
class House {
    String bedroom;
    String kitchen;
    String bathroom;
    int rooms = 2;
    private int underground = 1;
    static {
        System.out.println("Inside Parent static block");
    }
    public House() {
        System.out.println("Inside House constructor");
    }public House(String message) {
        System.out.println(message);
    }
    public void cook() {
        System.out.println("Cooking in House");
    }
    public void bath() {
        System.out.println("Bathing in House");
    }
}
class Bungalo extends House {
//    String bedroom;
//    String kitchen;
//    String bathroom;
//    int rooms = 5;
    int balcony = 3;
    int swimmingPool = 2;
    int gym = 1;
    static {
        System.out.println("Inside Child static block");
    }
//    public void cook() {
//        System.out.println("Cooking in House");
//    }
//    public void bath() {
//        System.out.println("Bathing in House");
//    }
    public Bungalo() {
        super("This is Bungalo");
        System.out.println("Inside Bangalo constructor");
    }
    public void gym() {
        System.out.println("Gym in House");
    }
    public void gardening() {
        System.out.println("Garden in House");
    }
    public void cook() {
        System.out.println("Cooking in Bungalo");
    }
    public void display() {
        super.cook();
        cook();
    }
}
class LuxuryBungalow extends Bungalo {
    public LuxuryBungalow() {
        System.out.println("Inside Luxury bungalow");
    }
}
class Mension extends LuxuryBungalow {
    public Mension() {
        System.out.println("Inside Mension");
    }
}
public class InheritaceInJava {
    public static void main(String[] args) {
//        House house = new House();
//        house.bedroom = "Parents's House bedroom";
//        Bungalo bungalo = new Bungalo();
//        bungalo.bedroom = "My bedroom";
//        bungalo.bath();
//        System.out.println(house.bedroom + " " + bungalo.bedroom);
//        bungalo.gym();
//        bungalo.display();
//        House house = new Bungalo();
//        house.cook();
//        bungalo.gym();
        Mension mension = new Mension();
    }
}
