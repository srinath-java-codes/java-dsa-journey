import java.util.*;

public class Sumof2numbers{
    public static int addingTwoNum(int a, int b){
        return a + b;
    }    

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Sum of two numbers: " + addingTwoNum( a, b));
    }
}