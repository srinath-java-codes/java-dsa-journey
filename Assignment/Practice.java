
import java.util.*;

public class Practice {

// 1. Enter 3 numbers from the user & make a function to print their average.
    public static int printAverage(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println("Average of 3 numbers is: " + printAverage(a, b, c));
    }
}
