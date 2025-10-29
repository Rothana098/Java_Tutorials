public class Operators {
    public static void main(String[] args) {
        // Arithmetic Operators
        int a = 50;
        int b = 10;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);
        // Relational Operators
        System.out.println(23 > 21);
        System.out.println(45 > 60);
        System.out.println(54 == 54);
        System.out.println(67 != 67);
        System.out.println(23 >= 23);
        System.out.println(32 <= 56);
        // Logical Operator --> AND, OR, NOT
        System.out.println(34 > 23 && 67 < 100);
        System.out.println(45 > 21 || 56 > 100);
        System.out.println(!false);
        // Unary operator -> ++, --
        int x = 2;
//        x = x + 1; -> 3
//        x++; // -> 2
        ++x; // -> 3
        x--;
        --x;
        System.out.println(x);
    }
}
