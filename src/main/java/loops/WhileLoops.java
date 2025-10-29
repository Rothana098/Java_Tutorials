package loops;

public class WhileLoops {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 10) {
            System.out.println("7 x " + i + " = " + 7 * i);
            i++;
        }
        System.out.println("----------");
        i = 0;
        do {
            System.out.println("7 x " + i + " = " + 7 * i);
            i++;
        } while (i > 0 && i <= 10);
        System.out.println("----------");
        i = 0;
        for (; i <= 10;) {
            System.out.println("7 x " + i + " = " + 7 * i);
            i++;
        }
    }
}
