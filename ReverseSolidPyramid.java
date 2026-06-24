import java.util.*;

public class ReverseSolidPyramid {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no. of rows: ");
        int rows = sc.nextInt();

        int i, j, k;

        for (i = 1; i <= rows; i++) {

            for (j = 1; j <= i - 1; j++) {
                System.out.print(" ");
            }

            for (k = 1; k <= 2 * rows - 2 * i + 1; k++) {
                System.out.print("* ");
            }

            System.out.println();
        }
        sc.close();

    }
}
