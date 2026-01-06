class halfPyramidwithNumbers{
    public static void main(String [] args){
        //  1
        //  1 2
        //  1 2 3
        //  1 2 3 4 
        //  1 2 3 4 5

        int n = 5;
        for(int i = 1; i<=n; i++){
            for(int j = 1; j<=i; j++){
                System.out.print(j+" ");
            }
            // for(int j = 1; j<=n-1; j++){
            //     System.out.print(" ");
            // }
            System.out.println();
        }

    }
}