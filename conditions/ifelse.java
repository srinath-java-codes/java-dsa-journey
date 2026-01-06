import java.util.*;

class ifelse{
    public static void main (String [] args){


        //if else
        // Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();

        // if (a>=18){
        //     System.out.println("He's adult");
        // }
        // else{
        //     System.out.println("He's not adult");
        // }
    
    

        //if else, else if 

        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();

        if(a == b){
            System.out.println("a is equal to b");
        }
        else if (a > b){
            System.out.println("a greater than b");
        }
        else {
            System.out.println("a is lesser");

        }

    }
}