package exceptions;

import java.util.Scanner;

public class ExceptionHandling {
    public static void main(String[] args) {
        int num1 = 5;
        int num2 = 1;
        int[] nums = {1,2,3,4};
        try(Scanner sc = new Scanner(System.in)) {
            System.out.println(num1/num2);
            System.out.println(nums[4]);
//        } catch (Exception e) {
//        } catch (IndexOutOfBoundsException e) {
//        } catch (ArithmeticException e) {
//            System.out.println("Divide by Zero is invalid");
//        } catch (ArrayIndexOutOfBoundsException e) {
//            System.out.println("Invalid Index of Array");
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
        String str = null;
        if (str == null) {
            System.out.println("Invalid!");
        } else {
            System.out.println(str.length());
        }
//        sc.close();
        System.out.println("End of Program!");
    }
}
