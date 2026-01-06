import java.util.*;

class Nestedif{
    public static void main(String [] args){

// Given an integer n, check:
// If the number is positive
// then check if it is even or odd
// Print accordingly
// Expected Output:
// "Positive Even"
// "Positive Odd"
// "Not Positive"
// Example:
// Input: 8 → Output: Positive Even
// Input: 7 → Output: Positive Odd
// Input: -3 → Output: Not Positive


        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if(n > 0 ){
            if(n % 2 == 0){
                System.out.println("Positive Even");
            } else{
                System.out.println("Positive Odd");
            }
        }else{
            System.out.println("Not Positive");
        }

    }
}