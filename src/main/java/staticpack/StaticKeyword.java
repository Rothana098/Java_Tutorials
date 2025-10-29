package staticpack;
class Animal {
    static int eyes = 2;
    String name;
    static {
        eyes = 3;
    }
    public static void walk() {
        System.out.println("Animal can walk");
    }
}
public class StaticKeyword {
    public static void main(String[] args) {
//        Animal a1 = new Animal();
//        a1.eyes = 2;
//        System.out.println(a1.eyes);
//        a1.name = "Tiger";
//        a1.walk();
//        Animal a2 = new Animal();
//        a2.eyes = 2;
//        System.out.println(a2.eyes);
//        a2.eyes = 3;
//        System.out.println(a2.eyes);
//        System.out.println(a1.eyes);
//        a2.name = "Lion";
//        a2.walk();
        Animal.eyes = 2;
        System.out.println(Animal.eyes);
        Animal.walk();
    }
}
