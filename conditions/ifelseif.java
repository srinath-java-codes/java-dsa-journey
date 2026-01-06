import java.util.*;


class ifelseif{
    public static void main(String [] args){

// Given an integer n, print:
// "Small" if n < 10
// "Medium" if 10 ≤ n < 100
// "Large" if n ≥ 100
// Example:
// Input: 7 → Output: Small
// Input: 45 → Output: Medium
// Input: 120 → Output: Large

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

       if (n<10){
        System.out.println("Small");
       } else if (10 <=n && n < 100){
        System.out.println("medium");
       }else if(n >= 100){
        System.out.print("Large");
       }

    }
}