// 4. Write a function that takes in the radius as input and returns the circumference of a circle.

import java.util.*;

public class Practice4 {

    public static double getCircumference(double r) {
        return 2 * Math.PI * r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double r = sc.nextDouble();
        double result = getCircumference(r);

        System.out.println(result);
        sc.close();
    }
}
