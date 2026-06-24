import java.util.*;

public class MinArray {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int arr[] = { 10, 34, 9, 23 };
        int min = arr[0];
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("min element is: " + min);
        sc.close();

    }
}
