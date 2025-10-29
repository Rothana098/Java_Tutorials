package conditional;

public class SwitchCase {
    public static void main(String[] args) {
        int n = 5;
        /*
        switch (n) {
            case 1:
                System.out.println("I guessed 1");
                break;
            case 2:
                System.out.println("I guessed 2");
                break;
            case 3:
                System.out.println("I guessed 3");
                break;
            case 4:
                System.out.println("I guessed 4");
                break;
            case 5:
                System.out.println("I guessed 5");
                break;
            default:
                System.out.println("I guessed something not in range 1-5");
        }
         */
        /*
        switch(n) {
            case 1 -> System.out.println("I guessed 1");
            case 2 -> System.out.println("I guessed 2");
            case 3 -> System.out.println("I guessed 3");
            case 4 -> System.out.println("I guessed 4");
            case 5 -> System.out.println("I guessed 5");
            default -> System.out.println("I guessed something not in range 1-5");
        }
         */
        String result = switch(n) {
            case 1 -> "I guessed 1";
            case 2 -> {
                int sq = 2 * 2;
                yield "I guessed 2 and the square of 2 is " + sq;
            }
            case 3 -> "I guessed 3";
            case 4 -> "I guessed 4";
            case 5 -> "I guessed 5";
            default -> "I guessed something not in range 1-5";
        };
        System.out.println(result);
    }
}
