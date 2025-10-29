package abstraction;
interface Shape {
    void calculateArea(int... a);
}
class Student {
    int name;
    public void display() {
        System.out.println("Invoking display() method");
    }
}
public class AnonymousClassConcept {
    public static void main(String[] args) {
        Shape square = new Shape() {
            @Override
            public void calculateArea(int... a) {
                int area = a[0] * a[0];
                System.out.println("Area of square is: " + area);
            }
        };
        Shape rectangle = new Shape() {
            @Override
            public void calculateArea(int... a) {
                int length = a[0];
                int breadth = a[1];
                int area = length * breadth;
                System.out.println("Area of rectangle is: " + area);
            }
        };
        square.calculateArea(5);
        rectangle.calculateArea(4, 5);
        Student student = new Student();
        student.display();
        new Student().display();
    }
}
