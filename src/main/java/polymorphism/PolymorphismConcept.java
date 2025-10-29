package polymorphism;
class Shape {
    private final String name;
    Shape(String name) {
        this.name = name;
    }
    public void calArea(int size) {
        System.out.println("Area of " + name + " is " + size * size);
    }
    public void calArea(int len, int breadth) {
        System.out.println("Area of " + name + " is " + len * breadth);
    }
//    public void calArea(double size) {
//        System.out.println("Area of " + name + " is " + size * size);
//    }
}
class ThreeDShape extends Shape {
    private final String name;
    ThreeDShape(String name) {
        super(name);
        this.name = name;
    }
    @Override
    public void calArea(int size) {
        System.out.println("Area of " + name + " is " + size * size * 10);
    }
}
public class PolymorphismConcept {
    public static void main(String[] args) {
        Shape s1 = new Shape("square");
        s1.calArea(4);
        Shape s2 = new Shape("rectangle");
        s2.calArea(2, 6);
//        ThreeDShape t1 = new ThreeDShape("cube");
        Shape t1 = new ThreeDShape("cube");
        t1.calArea(5);
    }
}