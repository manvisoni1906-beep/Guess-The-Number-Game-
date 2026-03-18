class variablearguments{
    // static int sum(int a , int b){
    //     return a+b;
    // }

    // static int sum(int a, int b , int c){
    //     return a+b+c;
    // }

    // static int sum(int a, int b, int c, int d){
    //     return a+b+c+d;
    // }

    //  It means all the arguments that i received please pack into the array and provide me 
    // static int sum(int... arr){

    //  If we want to make a compulsory arguments then we use...
    static int sum(int x,int... arr){ // Atlesst one integer is required in this 

        //array is Available here as int[] arr;
        //  int result =0;
        int result =x;
        for(int a :arr){
            result += a; // result = result +a
        }
        return result;
    }

    public static void main(String[] args){
        System.out.println("Welcome to varags Tutorial! ");
        // System.out.println("The sum of Nothing is :" + sum()); // It will return 0 as 
        // we did not pass any value in its parameters

        /*
        we pass the value of x in this function and the int.. arr is empty 
        we have to pass a one argument as it is compulsory(x)
        */

        System.out.println("The sum of 1 is :" + sum(1));  

        System.out.println("The sum of 4 and 5 is :" + sum(4,5));
        System.out.println("The sum of 4,3 and 5 is :" + sum(4,3,5));
        System.out.println("The sum of 2, 4,3 and 5 is :" + sum(2,4,3,5));
       
    }
}