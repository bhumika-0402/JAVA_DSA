import java.util.*;

public class Rhombus {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no. of rows: ");
        int rows = sc.nextInt();
        int i, j, k;
        for (i = 1; i <= rows; i++) {
            for (j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            for (k = 1; k <= rows; k++) {
                System.out.print("* ");
            }

            System.out.println();
        }
        sc.close();

    }
}
