import java.util.*;

public class ReverseRightPyramid {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no. of rows: ");
        int rows = sc.nextInt();

        int i, j;
        for (i = 1; i <= rows; i++) {
            for (j = 1; j <= rows - i + 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();

    }
}