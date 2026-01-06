class patternpractice{
    public static void main(String[] args){

//================================================================================================================

        // 1. print pattern
        //
        //   *
        //   *
        //   *
        //   *

                // int row = 4;
                
                // for(int i = 1; i <= row; i++){
                //     for(int j = 1; j<=; j++){
                //         System.out.print("*");
                //     }
                //     System.out.println();
                // }

//================================================================================================================

        // 2. print 100 "*" in one line?
                // int row = 1;

                // for(int i = 1; i<=100; i++){
                //     System.out.print("*");
                // }


//================================================================================================================

        
        // 3. print a solid rectangle

        //  * * * * * 
        //  * * * * *
        //  * * * * *
        //  * * * * *

            // int n = 4;
            // int m = 5;

            // for(int i = 1; i<=n; i++){
            //     for(int j = 1; j <= m; j++){
            //         System.out.print("* ");
            //     }
            //     System.out.println();
            // }


//================================================================================================================

    //   4. print a hollow pattern 

    // * * * * * 
    // *       *
    // *       *
    // * * * * *

    // int row = 4;
    // int col = 5;

    // for(int i = 1; i <= row; i++){
    //     for(int j =1; j<=col; j++){
    //         if(i == 1 || j == 1 || i == row || j == col ){
    //             System.out.print("* ");
    //         }else{
    //             System.out.print("  ");
    //         }
    //     }
    //     System.out.println();
    // }

//================================================================================================================

    //  5. Print a Pattern: Half Pyramid

    //  *
    //  * *
    //  * * *
    //  * * * *

    // int n = 4;
    // for(int i = 1; i<=n; i++){
    //     for(int j =1; j<=i; j++){
    //         System.out.print("* ");
    //     }
    //     System.out.println();
    // }

//================================================================================================================

    //  6. Print the pattern: Inverted half pattern

    //      * * * *
    //      * * *
    //      * * 
    //      *


        // int n = 4;
        // for(int i = 1; i<= n; i++){
        //     for(int j = 1; j<=n-1+1; j++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

            // or we can solve like this also use decerement opperator 


        //   int n = 4;

        //   for(int i = n; i>=1; i--){
        //         for(int j = 1; j<=i; j++){
        //             System.out.print("* ");
        //         }
        //         System.out.println();
        //   }

//================================================================================================================

    // 7. Print the pattern: Inverted Half pyramid (roated by 180 deg)


            //         *
            //       * *
            //     * * * 
            //   * * * * 

        // int n = 4;
        // for(int i = 1; i <= n; i++){
        //     for(int j =1; j<= n-i; j++){
        //         System.out.print("  ");
        //     }

        //     for(int j =1; j<=i; j++){
        //         System.out.print("* ");
        //     }

        //     System.out.println();
        // }  


//================================================================================================================

    // 7. print the pattern, half pyd with numbers


        // 1
        // 1 2
        // 1 2 3 
        // 1 2 3 4
        // 1 2 3 4 5

        // int n = 5;
        // for(int i = 1; i<=n; i++){
        //     for(int j=1; j<= i; j++ ){
        //         System.out.print(j +" ");
        //     }
        //     System.out.println();
        // }

//================================================================================================================

        // 8. print the pattern inverted half pyd with numbers

        // 1 2 3 4 5
        // 1 2 3 4
        // 1 2 3
        // 1 2 
        // 1

        // int n = 5;
        // for(int i = n; i>=1; i--){
        //     for(int j =1; j<=i; j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }

                // OR
                
        // for (int i = 1; i<=n; i++){
        //     for(int j = 1; j<=n-i+1; j++){
        //         System.out.print(j+ " ");
        //     }
        //     System.out.println();
        // }

//================================================================================================================

        // 9.print the pattern Floyd's triangle

        // 1
        // 2 3 
        // 4 5 6
        // 7 8 9 10 
        // 11 12 13 14 15


                // int n = 5;
                // int num = 1;
                // for(int i = 1; i<=n; i++){
                //     for(int j =1; j<=i; j++){
                //         System.out.print(num+ " ");
                //         num++;
                //     }
                //     System.out.println();
                // }



//================================================================================================================

    // 10. print the pattern   0 - 1 Triangle

    //  1
    //  0 1
    //  1 0 1
    //  0 1 0 1
    //  1 0 1 0 1

        // int n = 5;
        // for(int i = 1; i <= n; i++){
        //     for(int j =1; j<=i; j++){
        //         if((i+j) % 2 == 0){
        //             System.out.print("1 ");
        //         } else {
        //             System.out.print("0 ");
        //         }
        //     }
        //     System.out.println();
        // }

//================================================================================================================

    // 11. print the pattern, Butterfly pattern

        //          *        *
        //          **      **
        //          ***    ***
        //          ****  ****
        //          **********
        //          **********
        //          ****  ****
        //          ***    ***
        //          **      **
        //          *        *

                // int n = 5;

                // for(int i = 1; i<=n; i++){
                //     for(int j = 1; j<=i; j++){
                //         System.out.print("*");
                //     }

                //     int spaces = 2 * (n-i);

                //     for(int j = 1; j<=spaces; j++){
                //         System.out.print(" ");
                //     }

                //     for(int j = 1; j<=i; j++){
                //         System.out.print("*");
                //     }
                //     System.out.println();
                // }

                // for(int i = n; i>=1; i--){
                //     for(int j =1; j<=i; j++){
                //         System.out.print("*");
                //     }

                //     int spaces = 2 * (n-i);
                    
                //     for(int j = 1; j<=spaces; j++){
                //         System.out.print(" ");
                //     }

                //     for(int j= 1; j<=i; j++){
                //         System.out.print("*");
                //     }

                //     System.out.println();

                // }


//================================================================================================================


    // 12. print the pattern: solid rhombus

    //     * * * * *
    //    * * * * *
    //   * * * * *
    //  * * * * *
    // * * * * *

        // int rows = 5;

        // for(int i =1; i<=rows; i++){
        //     for(int j = 1; j<=rows-i; j++){
        //         System.out.print(" ");
        //     }
        //     for (int j =1; j<=rows; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }


//================================================================================================================

    //13. print the pattern: Number Pyramid

        //           1 
        //          2 2 
        //         3 3 3 
        //        4 4 4 4 
        //       5 5 5 5 5 


    // int n = 5;
    // for(int i = 1; i<=n; i++){
    //     for(int j = 1; j<=n-i; j++){
    //         System.out.print(" ");
    //     }
    //     for(int j=1; j<=i; j++){
    //         System.out.print(i + " ");
    //     }

    //     System.out.println();
    // }


//================================================================================================================

    // 14. print the pattern: Palindromic pattern

    //         1
    //        212
    //       32123
    //      4321234
    //     543212345

            // int n = 5;
            // for(int i = 1; i<=n; i++){
            //     for(int j =1; j<=n-i; j++){
            //         System.out.print(" ");
            //     }

            //     for(int j = i; j>=1; j--){
            //         System.out.print(j);
            //     }

            //     for(int j =2; j<=i; j++){
            //         System.out.print(j);
            //     }

            //     System.out.println();
            // }



//================================================================================================================


int rows = 4;
for(int i = 1; i<= rows; i++){
    for(int j = 1; j<= rows-i; j++){
        System.out.print(" ");
    }

    for(int j = 1; j<= 2*i-1; j++){
       
            System.out.print("*");
       
    }

    
    System.out.println();


}

for(int i = rows; i>=1; i--){
    for(int j = 1; j<= rows-i; j++){
        System.out.print(" ");
    }

    for(int j = 1; j<= 2*i-1; j++){
       
            System.out.print("*");
       
    }

    
    System.out.println();


} 










    }
}