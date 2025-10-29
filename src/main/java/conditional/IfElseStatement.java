package conditional;

public class IfElseStatement {
    public static void main(String[] args) {
        int marks = 96;
        if (marks < 90) {
            if (marks == 99) {
                System.out.println("The student is topper!");
            }
            System.out.println("A+ grade");
        } else if (marks >= 80 && marks < 90) {
            System.out.println("A grade");
        } else {
            System.out.println("Less than A+ grade");
        }
        // Ternary Operator
        String result = marks >= 90 ? "A" : "Less than A+ grade";
        String result1 = marks >= 90 ? "A+ grade" : marks >= 80 && marks < 90 ? "A+ grade" : "Very Less Grade";
        System.out.println(result);
        System.out.println(result1);
    }
}
