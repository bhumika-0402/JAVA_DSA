import java.util.*;

public class arrayMultiply {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Total no. of values in array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        int mul = 1;
        n = arr.length;

        for (int i = 0; i < n; i++) {
            System.err.print("No. at index 0: ");
            arr[i] = sc.nextInt();
            mul = mul * arr[i];
        }

        System.out.println("array contain: ");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        System.out.println("multiply is: " + mul);

        sc.close();
    }
}