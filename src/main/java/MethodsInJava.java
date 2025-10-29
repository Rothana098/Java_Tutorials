import java.util.Scanner;

class MathOps {
    /*
    int num1 = 2;
    int num2 = 4;
    public void doSum() {
        System.out.println("Addition of 2 members is : " + (num1 + num2));
    }
     */
    int num1;
    int num2;
//    public MathOps() {
//        num1 = 2;
//        num2 = 5;
//    }
    public MathOps(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }
    public void add() {
        System.out.println("the addition of 2 numbers : " + (num1 + num2));
    }
    public int doSum(int num1, int num2) {
//        num1 = 2;
//        num2 = 4;
        return num1 + num2;
    }
    public String evenOrOdd(int num) {
        if (num % 2 == 0) {
            return "Number " + num + " is even";
        }
        return "Number " + num + " is odd";
    }
}

public class MethodsInJava {
    public static void main(String[] args) {
//        MathOps obj = new MathOps();
//        int sum = obj.doSum(2, 4);
//        System.out.println(sum * 2);
//        String ans = obj.evenOrOdd(41);
//        System.out.println(ans);
//        obj.add();
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        sc.nextLine();
        String s = sc.nextLine();
        int b = sc.nextInt();
        MathOps obj2 = new MathOps(a, b);
        obj2.add();
        sc.close();
    }
}
