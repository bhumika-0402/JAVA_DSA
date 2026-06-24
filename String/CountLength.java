import java.util.*;

public class CountLength {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Print character of the string: ");
        String n = sc.nextLine();
        int count = 0;
        for (int i = 0; i < n.length(); i++) {
            System.out.println(n.charAt(i));
            count = count + i;
        }
        sc.close();

    }
}