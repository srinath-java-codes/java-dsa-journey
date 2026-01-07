// 3. Write a function which takes in 2 numbers and returns the greater of those two.

import java.util.*;

public class Practice3 {

    public static int getGreater(int a, int b) {
        return (a>b) ? a : b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int result = getGreater(a, b);
        System.out.println(result);

        sc.close();
    }
}
