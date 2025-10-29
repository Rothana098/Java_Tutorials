package functionals;
@FunctionalInterface
interface Shape {
    void calculateArea(int... a);
    default void drew() {
        System.out.println("Drew shape");
    };
}
@FunctionalInterface
interface ThreeDShape {
//    void calVolume(int length, int breadth, int height);
    int calVolume(int length, int breadth, int height);
}
public class LambdaExpression {
    public static void main(String[] args) {
        Shape square =  a -> System.out.println("Area of square is: " + a[0] * a[0]);
        square.calculateArea(5);
        square.drew();
        Shape rectangle = a -> System.out.println("Area of rectangle is: " + a[0] * a[1]);
        rectangle.calculateArea(5, 6);
//        ThreeDShape cube = (a, b, c) -> System.out.println("Volume of cube is : " + a * b * c);
        ThreeDShape cube = (a, b, c) -> a * b * c;
        System.out.println(cube.calVolume(1, 2, 3));
    }
}
