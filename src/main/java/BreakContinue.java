public class BreakContinue {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i= i * 2) {
            if (i == 8) {
//                break;
                continue;
            }
            System.out.println(i);
        }
        System.out.println("End of loop");
    }
}
