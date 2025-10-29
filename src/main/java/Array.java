import java.util.Arrays;
import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        // 1st way
        int[] arr = new int[5];
        // max index = length - 1
//        arr[0] = 21;
//        arr[1] = 43;
//        arr[2] = 10;
//        arr[3] = 50;
//        arr[4] = 75;
//        System.out.println(arr[0]);
//        System.out.println(arr[1]);
//        System.out.println(arr[2]);
//        System.out.println(arr[3]);
//        System.out.println(arr[4]);
        // input using for-loop
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        // print arrat using for-loop
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }
        // enhanced for-loop
        for (int i : arr) {
            System.out.println(i);
        }
        // 2nd way
        String[] names = {"Ajay", "Vidya", "Sudarshan", "Ram"};
        System.out.println(names.length);
    }
}
