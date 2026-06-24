import java.util.*;

public class MaxArray {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int arr[] = { 10, 34, 9, 23 };
        int max = arr[0];
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("max element is: " + max);

        sc.close();
    }
}
